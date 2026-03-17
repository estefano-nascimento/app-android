package br.com.xpinc.acquisition.commons.state;

import java.util.HashMap;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR4\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000fj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandleImp;", "Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;", "<init>", "()V", "", "p0", "", "p1", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/Object;)V", "(Ljava/lang/String;)Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "()Ljava/util/Set;", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSaveStateHandleImp implements AcquisitionSaveStateHandle {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final HashMap<String, Object> FlutterError = new HashMap<>();

    @Inject
    public AcquisitionSaveStateHandleImp() {
    }

    @Override // br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle
    public final void FlutterError(String p0, Object p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.put(p0, p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.put(p0, p1);
            int i3 = 10 / 0;
        }
    }

    @Override // br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle
    public final Object FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = this.FlutterError.get(p0);
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return obj;
    }

    @Override // br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle
    public final Set<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.FlutterError.keySet(), "");
            throw null;
        }
        Set<String> setKeySet = this.FlutterError.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "");
        int i3 = IsEnabledMessage + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 34 / 0;
        }
        return setKeySet;
    }
}
