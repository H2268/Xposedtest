package com.qq.xposedtest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VideoData {
    private String categorySchema;
    private int contentType;
    private boolean disableInsertAd;
    private int duration;
    private boolean episode;
    private int episodeCnt;
    private String episodeRightText;
    private boolean followed;
    private int followedCnt;
    private Object payInfo;
    private Object recordInfo;
    private String seriesColorHex;
    private String seriesCover;
    private long seriesId;
    private String seriesIntro;
    private int seriesPlayCnt;
    private int seriesStatus;
    private String seriesTitle;
    private Object shareInfo;
    private int status;
    private List<Video> videoList;
    private int videoPlatform;

    public long getSeriesId() {
        return this.seriesId;
    }

    public void setSeriesId(long seriesId) {
        this.seriesId = seriesId;
    }

    public boolean isFollowed() {
        return this.followed;
    }

    public void setFollowed(boolean followed) {
        this.followed = followed;
    }

    public int getSeriesPlayCnt() {
        return this.seriesPlayCnt;
    }

    public void setSeriesPlayCnt(int seriesPlayCnt) {
        this.seriesPlayCnt = seriesPlayCnt;
    }

    public String getEpisodeRightText() {
        return this.episodeRightText;
    }

    public void setEpisodeRightText(String episodeRightText) {
        this.episodeRightText = episodeRightText;
    }

    public String getSeriesTitle() {
        return this.seriesTitle;
    }

    public void setSeriesTitle(String seriesTitle) {
        this.seriesTitle = seriesTitle;
    }

    public String getSeriesIntro() {
        return this.seriesIntro;
    }

    public void setSeriesIntro(String seriesIntro) {
        this.seriesIntro = seriesIntro;
    }

    public List<Video> getVideoList() {
        return this.videoList;
    }

    public void setVideoList(List<Video> videoList) {
        this.videoList = videoList;
    }

    public boolean isEpisode() {
        return this.episode;
    }

    public void setEpisode(boolean episode) {
        this.episode = episode;
    }

    public int getEpisodeCnt() {
        return this.episodeCnt;
    }

    public void setEpisodeCnt(int episodeCnt) {
        this.episodeCnt = episodeCnt;
    }

    public int getSeriesStatus() {
        return this.seriesStatus;
    }

    public void setSeriesStatus(int seriesStatus) {
        this.seriesStatus = seriesStatus;
    }

    public String getSeriesCover() {
        return this.seriesCover;
    }

    public void setSeriesCover(String seriesCover) {
        this.seriesCover = seriesCover;
    }

    public int getVideoPlatform() {
        return this.videoPlatform;
    }

    public void setVideoPlatform(int videoPlatform) {
        this.videoPlatform = videoPlatform;
    }

    public int getFollowedCnt() {
        return this.followedCnt;
    }

    public void setFollowedCnt(int followedCnt) {
        this.followedCnt = followedCnt;
    }

    public String getSeriesColorHex() {
        return this.seriesColorHex;
    }

    public void setSeriesColorHex(String seriesColorHex) {
        this.seriesColorHex = seriesColorHex;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getCategorySchema() {
        return this.categorySchema;
    }

    public void setCategorySchema(String categorySchema) {
        this.categorySchema = categorySchema;
    }

    public int getContentType() {
        return this.contentType;
    }

    public void setContentType(int contentType) {
        this.contentType = contentType;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public boolean isDisableInsertAd() {
        return this.disableInsertAd;
    }

    public void setDisableInsertAd(boolean disableInsertAd) {
        this.disableInsertAd = disableInsertAd;
    }

    public Object getPayInfo() {
        return this.payInfo;
    }

    public void setPayInfo(Object payInfo) {
        this.payInfo = payInfo;
    }

    public Object getShareInfo() {
        return this.shareInfo;
    }

    public void setShareInfo(Object shareInfo) {
        this.shareInfo = shareInfo;
    }

    public Object getRecordInfo() {
        return this.recordInfo;
    }

    public void setRecordInfo(Object recordInfo) {
        this.recordInfo = recordInfo;
    }

    public VideoData(long seriesId, boolean followed, int seriesPlayCnt, String episodeRightText, String seriesTitle, String seriesIntro, List<Video> videoList, boolean episode, int episodeCnt, int seriesStatus, String seriesCover, int videoPlatform, int followedCnt, String seriesColorHex, int status, String categorySchema, int contentType, int duration, boolean disableInsertAd, Object payInfo, Object shareInfo, Object recordInfo) {
        this.seriesId = seriesId;
        this.followed = followed;
        this.seriesPlayCnt = seriesPlayCnt;
        this.episodeRightText = episodeRightText;
        this.seriesTitle = seriesTitle;
        this.seriesIntro = seriesIntro;
        this.videoList = videoList;
        this.episode = episode;
        this.episodeCnt = episodeCnt;
        this.seriesStatus = seriesStatus;
        this.seriesCover = seriesCover;
        this.videoPlatform = videoPlatform;
        this.followedCnt = followedCnt;
        this.seriesColorHex = seriesColorHex;
        this.status = status;
        this.categorySchema = categorySchema;
        this.contentType = contentType;
        this.duration = duration;
        this.disableInsertAd = disableInsertAd;
        this.payInfo = payInfo;
        this.shareInfo = shareInfo;
        this.recordInfo = recordInfo;
    }

    static class Video {
        private String adUrlData;
        private String autoPlay;
        private int contentType;
        private String copyright;
        private String cover;
        private int diggedCount;
        private boolean disablePlay;
        private int duration;
        private boolean episode;
        private int episodeCnt;
        private String followed;
        private String horizCover;
        private String materialId;
        private String seriesId;
        private String title;
        private String top;
        private boolean userDigg;
        private boolean vertical;
        private String vid;
        private int vidIndex;
        private String videoDesc;
        private int videoPlatform;
        private String voiced;

        public String getVid() {
            return this.vid;
        }

        public void setVid(String vid) {
            this.vid = vid;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String cover) {
            this.cover = cover;
        }

        public int getDuration() {
            return this.duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getVideoDesc() {
            return this.videoDesc;
        }

        public void setVideoDesc(String videoDesc) {
            this.videoDesc = videoDesc;
        }

        public String getAdUrlData() {
            return this.adUrlData;
        }

        public void setAdUrlData(String adUrlData) {
            this.adUrlData = adUrlData;
        }

        public String getMaterialId() {
            return this.materialId;
        }

        public void setMaterialId(String materialId) {
            this.materialId = materialId;
        }

        public String getSeriesId() {
            return this.seriesId;
        }

        public void setSeriesId(String seriesId) {
            this.seriesId = seriesId;
        }

        public int getDiggedCount() {
            return this.diggedCount;
        }

        public void setDiggedCount(int diggedCount) {
            this.diggedCount = diggedCount;
        }

        public boolean isUserDigg() {
            return this.userDigg;
        }

        public void setUserDigg(boolean userDigg) {
            this.userDigg = userDigg;
        }

        public boolean isEpisode() {
            return this.episode;
        }

        public void setEpisode(boolean episode) {
            this.episode = episode;
        }

        public boolean isVertical() {
            return this.vertical;
        }

        public void setVertical(boolean vertical) {
            this.vertical = vertical;
        }

        public String getTop() {
            return this.top;
        }

        public void setTop(String top) {
            this.top = top;
        }

        public String getAutoPlay() {
            return this.autoPlay;
        }

        public void setAutoPlay(String autoPlay) {
            this.autoPlay = autoPlay;
        }

        public String getFollowed() {
            return this.followed;
        }

        public void setFollowed(String followed) {
            this.followed = followed;
        }

        public String getVoiced() {
            return this.voiced;
        }

        public void setVoiced(String voiced) {
            this.voiced = voiced;
        }

        public int getContentType() {
            return this.contentType;
        }

        public void setContentType(int contentType) {
            this.contentType = contentType;
        }

        public String getCopyright() {
            return this.copyright;
        }

        public void setCopyright(String copyright) {
            this.copyright = copyright;
        }

        public int getEpisodeCnt() {
            return this.episodeCnt;
        }

        public void setEpisodeCnt(int episodeCnt) {
            this.episodeCnt = episodeCnt;
        }

        public int getVideoPlatform() {
            return this.videoPlatform;
        }

        public void setVideoPlatform(int videoPlatform) {
            this.videoPlatform = videoPlatform;
        }

        public int getVidIndex() {
            return this.vidIndex;
        }

        public void setVidIndex(int vidIndex) {
            this.vidIndex = vidIndex;
        }

        public boolean isDisablePlay() {
            return this.disablePlay;
        }

        public void setDisablePlay(boolean disablePlay) {
            this.disablePlay = disablePlay;
        }

        public String getHorizCover() {
            return this.horizCover;
        }

        public void setHorizCover(String horizCover) {
            this.horizCover = horizCover;
        }

        public Video(String vid, String cover, int duration, String title, String videoDesc, String adUrlData, String materialId, String seriesId, int diggedCount, boolean userDigg, boolean episode, boolean vertical, String top, String autoPlay, String followed, String voiced, int contentType, String copyright, int episodeCnt, int videoPlatform, int vidIndex, boolean disablePlay, String horizCover) {
            this.vid = vid;
            this.cover = cover;
            this.duration = duration;
            this.title = title;
            this.videoDesc = videoDesc;
            this.adUrlData = adUrlData;
            this.materialId = materialId;
            this.seriesId = seriesId;
            this.diggedCount = diggedCount;
            this.userDigg = userDigg;
            this.episode = episode;
            this.vertical = vertical;
            this.top = top;
            this.autoPlay = autoPlay;
            this.followed = followed;
            this.voiced = voiced;
            this.contentType = contentType;
            this.copyright = copyright;
            this.episodeCnt = episodeCnt;
            this.videoPlatform = videoPlatform;
            this.vidIndex = vidIndex;
            this.disablePlay = disablePlay;
            this.horizCover = horizCover;
        }
    }

    public static VideoData parse(String response) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(response).path("data").path("video_data");
        long seriesId = rootNode.path("series_id").asLong();
        boolean followed = rootNode.path("followed").asBoolean();
        int seriesPlayCnt = rootNode.path("series_play_cnt").asInt();
        String episodeRightText = rootNode.path("episode_right_text").asText();
        String seriesTitle = rootNode.path("series_title").asText();
        String seriesIntro = rootNode.path("series_intro").asText();
        List<Video> videoList = new ArrayList<>();
        JsonNode videoListNode = rootNode.path("video_list");
        Iterator<JsonNode> it = videoListNode.iterator();
        while (true) {
            ObjectMapper objectMapper2 = objectMapper;
            Iterator<JsonNode> it2 = it;
            long seriesId2 = seriesId;
            if (it.hasNext()) {
                JsonNode videoNode = it2.next();
                Video video = new Video(videoNode.path("vid").asText(), videoNode.path("cover").asText(), videoNode.path("duration").asInt(), videoNode.path("title").asText(), videoNode.path("video_desc").asText(), videoNode.path("ad_url_data").asText(null), videoNode.path("material_id").asText(null), videoNode.path("series_id").asText(), videoNode.path("digged_count").asInt(), videoNode.path("user_digg").asBoolean(), videoNode.path("episode").asBoolean(), videoNode.path("vertical").asBoolean(), videoNode.path("top").asText(null), videoNode.path("auto_play").asText(null), videoNode.path("followed").asText(null), videoNode.path("voiced").asText(null), videoNode.path("content_type").asInt(), videoNode.path("copyright").asText(), videoNode.path("episode_cnt").asInt(), videoNode.path("video_platform").asInt(), videoNode.path("vid_index").asInt(), videoNode.path("disable_play").asBoolean(), videoNode.path("horiz_cover").asText());
                videoList.add(video);
                it = it2;
                seriesId = seriesId2;
                objectMapper = objectMapper2;
            } else {
                boolean episode = rootNode.path("episode").asBoolean();
                int episodeCnt = rootNode.path("episode_cnt").asInt();
                int seriesStatus = rootNode.path("series_status").asInt();
                String seriesCover = rootNode.path("series_cover").asText();
                int videoPlatform = rootNode.path("video_platform").asInt();
                int followedCnt = rootNode.path("followed_cnt").asInt();
                String seriesColorHex = rootNode.path("series_color_hex").asText();
                int status = rootNode.path("status").asInt();
                String categorySchema = rootNode.path("category_schema").asText();
                int contentType = rootNode.path("content_type").asInt();
                int duration = rootNode.path("duration").asInt();
                boolean disableInsertAd = rootNode.path("disable_insert_ad").asBoolean();
                JsonNode payInfo = rootNode.path("pay_info");
                JsonNode shareInfo = rootNode.path("share_info");
                JsonNode recordInfo = rootNode.path("record_info");
                return new VideoData(seriesId2, followed, seriesPlayCnt, episodeRightText, seriesTitle, seriesIntro, videoList, episode, episodeCnt, seriesStatus, seriesCover, videoPlatform, followedCnt, seriesColorHex, status, categorySchema, contentType, duration, disableInsertAd, payInfo, shareInfo, recordInfo);
            }
        }
    }
}
