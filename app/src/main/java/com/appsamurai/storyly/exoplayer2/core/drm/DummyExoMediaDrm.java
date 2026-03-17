package com.appsamurai.storyly.exoplayer2.core.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import com.appsamurai.storyly.exoplayer2.common.drm.DrmInitData;
import com.appsamurai.storyly.exoplayer2.common.util.Util;
import com.appsamurai.storyly.exoplayer2.core.analytics.PlayerId;
import com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm;
import com.appsamurai.storyly.exoplayer2.decoder.CryptoConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class DummyExoMediaDrm implements ExoMediaDrm {
    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void acquire() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void closeSession(byte[] bArr) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final int getCryptoType() {
        return 1;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final PersistableBundle getMetrics() {
        return null;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void release() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void setOnEventListener(ExoMediaDrm.OnEventListener onEventListener) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void setOnExpirationUpdateListener(ExoMediaDrm.OnExpirationUpdateListener onExpirationUpdateListener) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void setOnKeyStatusChangeListener(ExoMediaDrm.OnKeyStatusChangeListener onKeyStatusChangeListener) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void setPropertyByteArray(String str, byte[] bArr) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void setPropertyString(String str, String str2) {
    }

    public static DummyExoMediaDrm getInstance() {
        return new DummyExoMediaDrm();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final ExoMediaDrm.KeyRequest getKeyRequest(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final byte[] getPropertyByteArray(String str) {
        return Util.EMPTY_BYTE_ARRAY;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final CryptoConfig createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final /* synthetic */ void setPlayerIdForSession(byte[] bArr, PlayerId playerId) {
        ExoMediaDrm.CC.$default$setPlayerIdForSession(this, bArr, playerId);
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.drm.ExoMediaDrm
    public final String getPropertyString(String str) {
        return "";
    }
}
