package br.com.xpinc.mobile.facade;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facade/AntifraudMFAEnrollmentChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "", "behavior", "", "antifraudMFAEnrollment", "(I)V", "canEnrollMFA", "()V", "", "getChannelName", "()Ljava/lang/String;", "getEventChannelName"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AntifraudMFAEnrollmentChannel extends BaseChannel, BaseEventChannel {
    void antifraudMFAEnrollment(int behavior);

    void canEnrollMFA();

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    String getEventChannelName();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public static String getEventChannelName(AntifraudMFAEnrollmentChannel antifraudMFAEnrollmentChannel) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return "xpinc.flutter.facade/antifraud_mfa_enrollment_listener";
        }

        public static String getChannelName(AntifraudMFAEnrollmentChannel antifraudMFAEnrollmentChannel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 3;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 117;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return "xpinc.flutter.facade/antifraud_mfa_enrollment";
            }
            throw null;
        }
    }
}
