package br.com.topaz.y;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.face.Face;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    @SerializedName("t")
    private long a;

    @SerializedName("s")
    private Float b;

    @SerializedName("l")
    private Float c;

    @SerializedName("r")
    private Float d;

    @SerializedName("y")
    private Float e;

    @SerializedName("z")
    private Float f;

    @SerializedName("i")
    private int g;

    @SerializedName(com.appsamurai.storyly.util.ui.blur.c.c)
    private Integer h;

    public boolean a() {
        Integer num = this.h;
        return num != null && num.intValue() == 1;
    }

    public a(Face face, int i, boolean z) {
        this.b = face.getSmilingProbability();
        this.c = face.getLeftEyeOpenProbability();
        this.d = face.getRightEyeOpenProbability();
        this.e = Float.valueOf(face.getHeadEulerAngleY());
        this.f = Float.valueOf(face.getHeadEulerAngleZ());
        this.g = i;
        this.h = z ? 1 : null;
        this.a = System.currentTimeMillis();
    }

    public a(int i) {
        this.a = System.currentTimeMillis();
        this.g = i;
    }
}
