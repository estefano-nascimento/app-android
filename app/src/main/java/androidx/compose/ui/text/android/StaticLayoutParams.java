package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b,\b\u0002\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u0004\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b \u0010!R\u0017\u0010\"\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001c\u0010&\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u001a\u0010,\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b,\u0010(R\u001a\u0010$\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b)\u0010(R\u001a\u0010/\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010(R\u001a\u00102\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b/\u00101R\u001a\u0010-\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b-\u0010(R\u001c\u00103\u001a\u0004\u0018\u00010\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b2\u00105R\u001a\u0010.\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b3\u0010(R\u001a\u00106\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b7\u0010(R\u001a\u00108\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R\u001a\u0010<\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u00109\u001a\u0004\b;\u0010:R\u001a\u0010;\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010'\u001a\u0004\b6\u0010(R\u001a\u00107\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u001c\u0010A\u001a\u0004\u0018\u00010\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00105R\u001a\u0010?\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010'\u001a\u0004\bC\u0010(R\u001a\u0010B\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bB\u0010ER\u001a\u0010C\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010F\u001a\u0004\b?\u0010GR\u001a\u0010@\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\bA\u00100\u001a\u0004\bA\u00101R\u001a\u0010I\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010'\u001a\u0004\bI\u0010("}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutParams;", "", "", "p0", "", "p1", "p2", "Landroid/text/TextPaint;", "p3", "p4", "Landroid/text/TextDirectionHeuristic;", "p5", "Landroid/text/Layout$Alignment;", "p6", "p7", "Landroid/text/TextUtils$TruncateAt;", "p8", "p9", "", "p10", "p11", "p12", "", "p13", "p14", "p15", "p16", "p17", "p18", "", "p19", "p20", "<init>", "(Ljava/lang/CharSequence;IILandroid/text/TextPaint;ILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IFFIZZIIII[I[I)V", "IsEnabledMessage", "Landroid/text/Layout$Alignment;", "ColorUtils", "()Landroid/text/Layout$Alignment;", "FlutterError", "I", "()I", "ColorUtilsCompanion", "Landroid/text/TextUtils$TruncateAt;", "()Landroid/text/TextUtils$TruncateAt;", "IsEnabledMessageCompanion", "Messages_gKt", "WakelockPlusApi", "ToggleMessageCompanion", "Z", "()Z", "WakelockPlusApiCompanion", "ToggleMessage", "[I", "()[I", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", CoreConstants.Wrapper.Type.FLUTTER, "()F", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "Landroid/text/TextPaint;", "()Landroid/text/TextPaint;", "ICustomTabsCallbackDefault", "_BOUNDARY", "CoroutineDebuggingKt", "ICustomTabsCallback", "_CREATION", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "Landroid/text/TextDirectionHeuristic;", "()Landroid/text/TextDirectionHeuristic;", "ICustomTabsCallbackStub", "ICustomTabsCallback_Parcel"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StaticLayoutParams {
    private final float ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextUtils.TruncateAt FlutterError;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final boolean _BOUNDARY;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final int[] CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final int ICustomTabsCallback_Parcel;
    private final Layout.Alignment IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;
    private final int[] ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final TextPaint WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final float WakelockPlusApiCodec;
    private final int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final TextDirectionHeuristic _CREATION;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final CharSequence ICustomTabsCallback;

    public StaticLayoutParams(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i4, TextUtils.TruncateAt truncateAt, int i5, float f, float f2, int i6, boolean z, boolean z2, int i7, int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        this.ICustomTabsCallback = charSequence;
        this.ICustomTabsCallbackDefault = i;
        this.ColorUtils = i2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textPaint;
        this.ICustomTabsCallback_Parcel = i3;
        this._CREATION = textDirectionHeuristic;
        this.IsEnabledMessage = alignment;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        this.FlutterError = truncateAt;
        this.IsEnabledMessageCompanion = i5;
        this.WakelockPlusApiCodec = f;
        this.ArtificialStackFrames = f2;
        this.Messages_gKt = i6;
        this.WakelockPlusApiCompanion = z;
        this._BOUNDARY = z2;
        this.ColorUtilsCompanion = i7;
        this.WakelockPlusApi = i8;
        this.WakelockPlusApiCompanioncodec2 = i9;
        this.ToggleMessageCompanion = i10;
        this.ToggleMessage = iArr;
        this.CoroutineDebuggingKt = iArr2;
        if (i < 0 || i > i2) {
            throw new IllegalArgumentException("invalid start value".toString());
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            throw new IllegalArgumentException("invalid end value".toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid maxLines value".toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("invalid width value".toString());
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value".toString());
        }
        if (f < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value".toString());
        }
    }

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from getter */
    public final int getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from getter */
    public final boolean get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from getter */
    public final TextDirectionHeuristic get_CREATION() {
        return this._CREATION;
    }

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from getter */
    public final CharSequence getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public final int getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: _BOUNDARY, reason: from getter */
    public final int[] getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final TextPaint getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final float getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final float getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int[] getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final boolean getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TextUtils.TruncateAt getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Layout.Alignment getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
