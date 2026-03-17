package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014"}, d2 = {"Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;", "Lkotlinx/serialization/json/internal/Composer;", "Lkotlinx/serialization/json/internal/JsonWriter;", "p0", "", "p1", "<init>", "(Lkotlinx/serialization/json/internal/JsonWriter;Z)V", "", "", "ColorUtilsCompanion", "(B)V", "", "IsEnabledMessage", "(I)V", "", "(J)V", "", "FlutterError", "(S)V", "Z", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ComposerForUnsignedNumbers extends Composer {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerForUnsignedNumbers(JsonWriter jsonWriter, boolean z) {
        super(jsonWriter);
        Intrinsics.checkNotNullParameter(jsonWriter, "");
        this.IsEnabledMessageCompanion = z;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void IsEnabledMessage(int p0) {
        boolean z = this.IsEnabledMessageCompanion;
        String strM1942m = UByte$$ExternalSyntheticBackport0.m1942m(UInt.m1971constructorimpl(p0), 10);
        Intrinsics.checkNotNullParameter(strM1942m, "");
        if (z) {
            this.IsEnabledMessage.IsEnabledMessage(strM1942m);
        } else {
            this.IsEnabledMessage.FlutterError(strM1942m);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void ColorUtilsCompanion(long p0) {
        boolean z = this.IsEnabledMessageCompanion;
        long jM2050constructorimpl = ULong.m2050constructorimpl(p0);
        if (!z) {
            String strM$1 = UByte$$ExternalSyntheticBackport0.m$1(jM2050constructorimpl, 10);
            Intrinsics.checkNotNullParameter(strM$1, "");
            this.IsEnabledMessage.FlutterError(strM$1);
        } else {
            String strM$12 = UByte$$ExternalSyntheticBackport0.m$1(jM2050constructorimpl, 10);
            Intrinsics.checkNotNullParameter(strM$12, "");
            this.IsEnabledMessage.IsEnabledMessage(strM$12);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void ColorUtilsCompanion(byte p0) {
        boolean z = this.IsEnabledMessageCompanion;
        String strM1934toStringimpl = UByte.m1934toStringimpl(UByte.m1890constructorimpl(p0));
        Intrinsics.checkNotNullParameter(strM1934toStringimpl, "");
        if (z) {
            this.IsEnabledMessage.IsEnabledMessage(strM1934toStringimpl);
        } else {
            this.IsEnabledMessage.FlutterError(strM1934toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void FlutterError(short p0) {
        boolean z = this.IsEnabledMessageCompanion;
        String strM2201toStringimpl = UShort.m2201toStringimpl(UShort.m2157constructorimpl(p0));
        Intrinsics.checkNotNullParameter(strM2201toStringimpl, "");
        if (z) {
            this.IsEnabledMessage.IsEnabledMessage(strM2201toStringimpl);
        } else {
            this.IsEnabledMessage.FlutterError(strM2201toStringimpl);
        }
    }
}
