package br.com.xpinc.acquisition.base.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR,\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u00100\u000f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "", "T", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "<init>", "()V", "", "onCreate", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)V", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "Landroidx/lifecycle/MutableLiveData;", "FlutterError", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AcquisitionBaseViewModel<T> extends BaseViewModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final MutableLiveData<AcquisitionState<T, AcquisitionErrorVO>> ColorUtilsCompanion = new MutableLiveData<>();
    private final MutableLiveData<AcquisitionEvent> IsEnabledMessage = new MutableLiveData<>(AcquisitionEvent.Idle.INSTANCE);

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate();
            IsEnabledMessage().setValue(AcquisitionEvent.RequestScreen.INSTANCE);
            int i3 = 83 / 0;
        } else {
            super.onCreate();
            IsEnabledMessage().setValue(AcquisitionEvent.RequestScreen.INSTANCE);
        }
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
    }

    public final void ColorUtilsCompanion(AcquisitionActionVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            if (p0.getType() == AcquisitionComponentActionType.TRY_AGAIN) {
                int i3 = IsEnabledMessageCompanion + 79;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    IsEnabledMessage().setValue(AcquisitionEvent.RequestScreen.INSTANCE);
                    return;
                } else {
                    IsEnabledMessage().setValue(AcquisitionEvent.RequestScreen.INSTANCE);
                    int i4 = 38 / 0;
                    return;
                }
            }
            IsEnabledMessage().setValue(new AcquisitionEvent.ActionEvent(p0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if ((r5 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        IsEnabledMessage().setValue(new br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.ActionEvent(((br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable) r5).IsEnabledMessage()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        FlutterError().setValue(new br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error(br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE.getDEFAULT(), r5));
        r5 = br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.ColorUtils + 57;
        br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.IsEnabledMessageCompanion = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if ((r5 % 2) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        r5 = 51 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if ((r5 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r5 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        FlutterError().setValue(new br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error(((br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable) r5).ColorUtilsCompanion(), r5));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(java.lang.Throwable r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.IsEnabledMessageCompanion
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            boolean r1 = r5 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            r2 = 60
            int r2 = r2 / 0
            if (r1 == 0) goto L37
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            boolean r1 = r5 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            if (r1 == 0) goto L37
        L23:
            androidx.lifecycle.MutableLiveData r0 = r4.FlutterError()
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r1 = new br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error
            r2 = r5
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r2 = (br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable) r2
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r2 = r2.ColorUtilsCompanion()
            r1.<init>(r2, r5)
            r0.setValue(r1)
            return
        L37:
            boolean r1 = r5 instanceof br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable
            if (r1 == 0) goto L4e
            androidx.lifecycle.MutableLiveData r0 = r4.IsEnabledMessage()
            br.com.xpinc.acquisition.base.model.events.AcquisitionEvent$ActionEvent r1 = new br.com.xpinc.acquisition.base.model.events.AcquisitionEvent$ActionEvent
            br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable r5 = (br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable) r5
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r5 = r5.IsEnabledMessage()
            r1.<init>(r5)
            r0.setValue(r1)
            return
        L4e:
            androidx.lifecycle.MutableLiveData r1 = r4.FlutterError()
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r2 = new br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO$Companion r3 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r3 = r3.getDEFAULT()
            r2.<init>(r3, r5)
            r1.setValue(r2)
            int r5 = br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.ColorUtils
            int r5 = r5 + 57
            int r1 = r5 % 128
            br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L6f
            r5 = 51
            int r5 = r5 / 0
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel.IsEnabledMessage(java.lang.Throwable):void");
    }

    public final MutableLiveData<AcquisitionState<T, AcquisitionErrorVO>> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<AcquisitionState<T, AcquisitionErrorVO>> mutableLiveData = this.ColorUtilsCompanion;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<AcquisitionEvent> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<AcquisitionEvent> mutableLiveData = this.IsEnabledMessage;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }
}
