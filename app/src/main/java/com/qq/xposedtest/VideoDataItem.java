package com.qq.xposedtest;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class VideoDataItem {
    String category;
    String copyright;
    String cover;
    String episode_cnt;
    String rec_text;
    String score;
    private String title;
    private String vid;
    String video_desc;

    public VideoDataItem(String vid, String title, String episode_cnt, String rec_text, String category, String video_desc, String cover, String score, String copyright) {
        this.vid = vid;
        this.title = title;
        this.episode_cnt = episode_cnt;
        this.rec_text = rec_text;
        this.category = category;
        this.video_desc = video_desc;
        this.cover = cover;
        this.score = score;
        this.copyright = copyright;
        System.out.println("new 热度：" + rec_text);
    }

    public String toString() {
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("vid", this.vid);
            jsonObject.put("剧名", this.title);
            jsonObject.put("集数", this.episode_cnt);
            jsonObject.put("热度", this.rec_text);
            jsonObject.put("标签", this.category);
            jsonObject.put("简介", this.video_desc);
            jsonObject.put("封面", this.cover);
            jsonObject.put("评分", this.score);
            jsonObject.put("版权", this.copyright);
        } catch (Throwable th) {
        }
        System.out.println("热度：" + this.rec_text);
        return jsonObject.toString();
    }
}
