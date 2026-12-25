package com.qq.xposedtest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class JsonParser {
    private static final Map<String, String> map = new HashMap();

    public static List<VideoDataItem> parseVideoData(String jsonResponse) {
        List<VideoDataItem> videoDataItems = new ArrayList<>();
        try {
            JSONObject jsonObject = new JSONObject(jsonResponse);
            JSONObject dataObject = jsonObject.getJSONObject("data");
            JSONObject cellViewObject = dataObject.getJSONObject("cell_view");
            JSONArray cellDataArray = cellViewObject.getJSONArray("cell_data");
            for (int i = 0; i < cellDataArray.length(); i++) {
                JSONObject cellData = cellDataArray.getJSONObject(i);
                JSONArray videoDataArray = cellData.getJSONArray("video_data");
                int j = 0;
                while (j < videoDataArray.length()) {
                    JSONObject videoData = videoDataArray.getJSONObject(j);
                    String vid = videoData.optString("vid");
                    String title = videoData.optString("title");
                    String episodeCnt = videoData.optString("episode_cnt");
                    String recText = videoData.optString("rec_text");
                    String categorySchema = videoData.optString("category_schema");
                    String videoDesc = videoData.optString("video_desc");
                    String cover = videoData.optString("cover");
                    String score = videoData.optString("score");
                    String copyright = videoData.optString("copyright");
                    JSONObject jsonObject2 = jsonObject;
                    System.out.println("取热度：" + recText);
                    System.out.println("热度 video:" + videoData);
                    videoDataItems.add(new VideoDataItem(vid, title, episodeCnt, recText, categorySchema, videoDesc, cover, score, copyright));
                    j++;
                    jsonObject = jsonObject2;
                }
            }
        } catch (Exception e) {
            System.out.println("hxd e:" + e);
        }
        return videoDataItems;
    }
}
