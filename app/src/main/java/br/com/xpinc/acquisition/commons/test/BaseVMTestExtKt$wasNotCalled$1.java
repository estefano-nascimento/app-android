package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.ConstantMatcher;
import io.mockk.Matcher;
import io.mockk.MockKGateway;
import io.mockk.MockKMatcherScope;
import io.mockk.MockKVerificationScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseVMTestExtKt$wasNotCalled$1 implements Function1<MockKVerificationScope, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ Observer<T> FlutterError;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void FlutterError(MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        Observer<T> observer = this.FlutterError;
        Matcher matcher = (Matcher) new ConstantMatcher(true);
        MockKGateway.CallRecorder callRecorder = ((MockKMatcherScope) mockKVerificationScope).getCallRecorder();
        Intrinsics.reifiedOperationMarker(4, "T");
        observer.onChanged((T) callRecorder.matcher(matcher, Reflection.getOrCreateKotlinClass(Object.class)));
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(mockKVerificationScope);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }
}
