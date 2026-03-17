package br.com.oiti.certiface.data.model.challenge;

import android.graphics.Bitmap;
import com.google.gson.annotations.Expose;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!"}, d2 = {"Lbr/com/oiti/certiface/data/model/challenge/ChallengeDataResponse;", "", "", "mensagem", "", "grayscale", "", "tempoEmSegundos", "Lbr/com/oiti/certiface/data/model/challenge/TipoFaceResponse;", "tipoFace", "<init>", "(Ljava/lang/String;ZILbr/com/oiti/certiface/data/model/challenge/TipoFaceResponse;)V", "Landroid/graphics/Bitmap;", "decodedIcon", "Landroid/graphics/Bitmap;", "getDecodedIcon", "()Landroid/graphics/Bitmap;", "setDecodedIcon", "(Landroid/graphics/Bitmap;)V", "decodedMessage", "getDecodedMessage", "setDecodedMessage", "Z", "getGrayscale", "()Z", "Ljava/lang/String;", "getMensagem", "()Ljava/lang/String;", "I", "getTempoEmSegundos", "()I", "Lbr/com/oiti/certiface/data/model/challenge/TipoFaceResponse;", "getTipoFace", "()Lbr/com/oiti/certiface/data/model/challenge/TipoFaceResponse;"}, k = 1, mv = {1, 4, 2})
public final class ChallengeDataResponse {

    @Expose
    private Bitmap decodedIcon;

    @Expose
    private Bitmap decodedMessage;
    private final boolean grayscale;
    private final String mensagem;
    private final int tempoEmSegundos;
    private final TipoFaceResponse tipoFace;

    public ChallengeDataResponse(String str, boolean z, int i, TipoFaceResponse tipoFaceResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(tipoFaceResponse, "");
        this.mensagem = str;
        this.grayscale = z;
        this.tempoEmSegundos = i;
        this.tipoFace = tipoFaceResponse;
    }

    public final void setDecodedMessage(Bitmap bitmap) {
        this.decodedMessage = bitmap;
    }

    public final void setDecodedIcon(Bitmap bitmap) {
        this.decodedIcon = bitmap;
    }

    public final TipoFaceResponse getTipoFace() {
        return this.tipoFace;
    }

    public final int getTempoEmSegundos() {
        return this.tempoEmSegundos;
    }

    public final String getMensagem() {
        return this.mensagem;
    }

    public final boolean getGrayscale() {
        return this.grayscale;
    }

    public final Bitmap getDecodedMessage() {
        return this.decodedMessage;
    }

    public final Bitmap getDecodedIcon() {
        return this.decodedIcon;
    }
}
