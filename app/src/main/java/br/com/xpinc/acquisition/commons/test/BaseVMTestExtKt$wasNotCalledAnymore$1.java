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
public final class BaseVMTestExtKt$wasNotCalledAnymore$1 implements Function1<MockKVerificationScope, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    final /* synthetic */ Observer<T> IsEnabledMessage;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void ColorUtils(MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        Observer<T> observer = this.IsEnabledMessage;
        Matcher matcher = (Matcher) new ConstantMatcher(true);
        MockKGateway.CallRecorder callRecorder = ((MockKMatcherScope) mockKVerificationScope).getCallRecorder();
        Intrinsics.reifiedOperationMarker(4, "T");
        observer.onChanged((T) callRecorder.matcher(matcher, Reflection.getOrCreateKotlinClass(Object.class)));
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(mockKVerificationScope);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
