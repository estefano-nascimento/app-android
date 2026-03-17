package androidx.webkit.internal;

import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: classes6.dex */
public class WebMessagePayloadAdapter implements WebMessagePayloadBoundaryInterface {
    private final int ColorUtils;
    private final byte[] ColorUtilsCompanion;
    private final String IsEnabledMessage;

    public WebMessagePayloadAdapter(String str) {
        this.ColorUtils = 0;
        this.IsEnabledMessage = str;
        this.ColorUtilsCompanion = null;
    }

    public WebMessagePayloadAdapter(byte[] bArr) {
        this.ColorUtils = 1;
        this.IsEnabledMessage = null;
        this.ColorUtilsCompanion = bArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public String getAsString() {
        IsEnabledMessageCompanion(0);
        return this.IsEnabledMessage;
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public byte[] getAsArrayBuffer() {
        IsEnabledMessageCompanion(1);
        return (byte[]) Objects.requireNonNull(this.ColorUtilsCompanion);
    }

    private void IsEnabledMessageCompanion(int i) {
        if (this.ColorUtils == i) {
            return;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(i);
        sb.append(", but type is ");
        sb.append(this.ColorUtils);
        throw new IllegalStateException(sb.toString());
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public int getType() {
        return this.ColorUtils;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[0];
    }
}
