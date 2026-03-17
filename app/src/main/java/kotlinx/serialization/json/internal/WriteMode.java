package kotlinx.serialization.json.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\bj\u0002\b\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lkotlinx/serialization/json/internal/WriteMode;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;ICC)V", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.CORDOVA, "FlutterError", "WakelockPlusApi", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum WriteMode {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final char FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final char IsEnabledMessageCompanion;

    WriteMode(char c, char c2) {
        this.FlutterError = c;
        this.IsEnabledMessageCompanion = c2;
    }
}
