package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.provider.Settings;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.qq.xposedtest.R;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class OnePlusRedOneHelper {
    private static final String SETTING_KEY = "oneplus_red_one_enable";
    private static final ExecutorService IO = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "oneplus-red-one");
        t.setDaemon(true);
        return t;
    });

    private OnePlusRedOneHelper() {
    }

    public static void bind(final Activity act) {
        final MaterialSwitch sw = act.findViewById(R.id.red_one_disable_switch);
        final TextView statusTv = act.findViewById(R.id.red_one_status);
        if (sw == null || statusTv == null) {
            return;
        }
        final AtomicBoolean programmatic = new AtomicBoolean(false);
        sw.setOnCheckedChangeListener((buttonView, checked) -> {
            if (programmatic.get()) {
                return;
            }
            sw.setEnabled(false);
            statusTv.setText(checked ? "正在通过 Root 关闭时钟「红 1」…" : "正在恢复系统默认「红 1」…");
            final int targetVal = checked ? 0 : 1;
            IO.execute(() -> {
                final boolean ok = runSu("settings put system " + SETTING_KEY + " " + targetVal);
                act.runOnUiThread(() -> {
                    if (act.isFinishing() || act.isDestroyed()) {
                        return;
                    }
                    sw.setEnabled(true);
                    if (ok) {
                        Toast.makeText(act, checked ? "已关闭时钟「红 1」，实时生效" : "已恢复系统默认「红 1」", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(act, "切换失败：请确认已授予本应用 Root 权限", Toast.LENGTH_LONG).show();
                    }
                    refresh(act, programmatic, sw, statusTv);
                });
            });
        });
        refresh(act, programmatic, sw, statusTv);
    }

    private static void refresh(final Activity act, final AtomicBoolean programmatic, final MaterialSwitch sw, final TextView statusTv) {
        IO.execute(() -> {
            int val = readSetting(act);
            final boolean redOneDisabled = (val == 0);
            final String text = redOneDisabled
                    ? "当前状态：已关闭红 1（oneplus_red_one_enable = 0）\n桌面与锁屏时钟数字纯白显示，无需重启即时生效"
                    : "当前状态：系统默认红 1（oneplus_red_one_enable = " + val + "）\n打开上方开关即可通过 Root 一键关闭";
            act.runOnUiThread(() -> {
                if (act.isFinishing() || act.isDestroyed()) {
                    return;
                }
                programmatic.set(true);
                sw.setChecked(redOneDisabled);
                programmatic.set(false);
                statusTv.setText(text);
            });
        });
    }

    private static int readSetting(Activity act) {
        try {
            return Settings.System.getInt(act.getContentResolver(), SETTING_KEY, 1);
        } catch (Throwable ignored) {
            return 1;
        }
    }

    private static boolean runSu(String cmd) {
        try {
            Process p = new ProcessBuilder("su", "-c", cmd).redirectErrorStream(true).start();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
                while (br.readLine() != null) {
                    // drain output
                }
            }
            return p.waitFor() == 0;
        } catch (Throwable ignored) {
            return false;
        }
    }
}
