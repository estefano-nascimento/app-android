package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012"}, d2 = {"Landroidx/compose/runtime/KeyInfo;", "", "", "p0", "p1", "p2", "p3", "p4", "<init>", "(ILjava/lang/Object;III)V", "IsEnabledMessage", "I", "FlutterError", "ColorUtilsCompanion", "()I", "ColorUtils", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyInfo {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public KeyInfo(int i, Object obj, int i2, int i3, int i4) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils = i2;
        this.IsEnabledMessage = i3;
        this.FlutterError = i4;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Object getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
