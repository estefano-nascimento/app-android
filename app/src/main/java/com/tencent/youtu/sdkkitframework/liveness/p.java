package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.YtVideoEncoder;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes10.dex */
public class p {
    public YtVideoEncoder a = new YtVideoEncoder();
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public String f;
    public JSONArray g;
    public String h;
    public boolean i;
    public boolean j;

    public p(String str, int i, int i2, int i3, String str2) {
        this.f = str2;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.j = YtVideoEncoder.getMediaCodecInfo() == 0;
    }
}
