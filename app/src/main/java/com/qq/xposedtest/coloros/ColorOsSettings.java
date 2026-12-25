package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.TypedValue;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.qq.xposedtest.R;
import com.qq.xposedtest.RemotePrefs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorOsSettings.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/qq/xposedtest/coloros/ColorOsSettings;", "", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "ctx", "Landroid/content/Context;", "bind", "", "act", "Landroid/app/Activity;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorOsSettings {
    public static final ColorOsSettings INSTANCE = new ColorOsSettings();

    private ColorOsSettings() {
    }

    private final SharedPreferences prefs(Context ctx) {
        return RemotePrefs.INSTANCE.openModulePrefs(ctx, "coloros_enhance");
    }

    @JvmStatic
    public static final void bind(final Activity act) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(act, "act");
        LinearLayout container = (LinearLayout) act.findViewById(R.id.coloros_toggles_container);
        if (container == null) {
            return;
        }
        container.removeAllViews();
        final SharedPreferences sp = INSTANCE.prefs(act);
        Function1 dp = new Function1() { // from class: com.qq.xposedtest.coloros.ColorOsSettings$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ColorOsSettings.bind$lambda$0(act, ((Float) obj).floatValue()));
            }
        };
        int secondaryColor = act.getColor(R.color.text_secondary);
        int primaryColor = act.getColor(R.color.brand_on_container);
        String lastGroup = "";
        for (final ColorOsPrefs.ToggleItem item : ColorOsPrefs.INSTANCE.getITEMS()) {
            if (Intrinsics.areEqual(item.getGroup(), lastGroup)) {
                f = 2.0f;
                f2 = 12.0f;
            } else {
                lastGroup = item.getGroup();
                TextView textView = new TextView(act);
                f = 2.0f;
                textView.setText(item.getGroup());
                textView.setTextSize(12.5f);
                textView.setTypeface(null, 1);
                textView.setTextColor(primaryColor);
                f2 = 12.0f;
                textView.setPadding(0, ((Number) dp.invoke(Float.valueOf(container.getChildCount() == 0 ? 2.0f : 12.0f))).intValue(), 0, ((Number) dp.invoke(Float.valueOf(4.0f))).intValue());
                container.addView(textView);
            }
            LinearLayout row = new LinearLayout(act);
            row.setOrientation(0);
            row.setGravity(16);
            row.setPadding(0, ((Number) dp.invoke(Float.valueOf(6.0f))).intValue(), 0, ((Number) dp.invoke(Float.valueOf(6.0f))).intValue());
            LinearLayout textCol = new LinearLayout(act);
            textCol.setOrientation(1);
            int primaryColor2 = primaryColor;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMarginEnd(((Number) dp.invoke(Float.valueOf(f2))).intValue());
            textCol.setLayoutParams(layoutParams);
            TextView textView2 = new TextView(act);
            textView2.setText(item.getTitle());
            textView2.setTextSize(14.0f);
            textView2.setTypeface(null, 1);
            textCol.addView(textView2);
            TextView textView3 = new TextView(act);
            textView3.setText(item.getDesc());
            textView3.setTextSize(f2);
            textView3.setTextColor(secondaryColor);
            textView3.setPadding(0, ((Number) dp.invoke(Float.valueOf(f))).intValue(), 0, 0);
            textCol.addView(textView3);
            final MaterialSwitch materialSwitch = new MaterialSwitch(act);
            materialSwitch.setChecked(sp.getBoolean(item.getKey(), item.getDefaultValue()));
            materialSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.qq.xposedtest.coloros.ColorOsSettings$$ExternalSyntheticLambda1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ColorOsSettings.bind$lambda$8$lambda$7(sp, item, act, compoundButton, z);
                }
            });
            row.addView(textCol);
            row.addView(materialSwitch);
            row.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.ColorOsSettings$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    materialSwitch.toggle();
                }
            });
            container.addView(row);
            primaryColor = primaryColor2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bind$lambda$0(Activity $act, float v) {
        return (int) TypedValue.applyDimension(1, v, $act.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$8$lambda$7(SharedPreferences $sp, ColorOsPrefs.ToggleItem $item, Activity $act, CompoundButton compoundButton, boolean checked) {
        $sp.edit().putBoolean($item.getKey(), checked).apply();
        Toast.makeText($act, $item.getTitle() + "已" + (checked ? "开启" : "关闭") + "（重启对应系统进程生效）", 0).show();
    }
}
