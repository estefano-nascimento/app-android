package br.com.xpinc.mobile.commons.dynamiclink.domain;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamiclink/domain/SelectedDynamicLinkEnvironmentImpl;", "Lbr/com/xpinc/mobile/commons/dynamiclink/domain/SelectedDynamicLinkEnvironment;", "Lbr/com/xpinc/mobile/commons/dynamiclink/domain/DynamicLinkEnvironment;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/dynamiclink/domain/DynamicLinkEnvironment;)V", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/dynamiclink/domain/DynamicLinkEnvironment;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/dynamiclink/domain/DynamicLinkEnvironment;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectedDynamicLinkEnvironmentImpl implements SelectedDynamicLinkEnvironment {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DynamicLinkEnvironment IsEnabledMessageCompanion;

    @Inject
    public SelectedDynamicLinkEnvironmentImpl(DynamicLinkEnvironment dynamicLinkEnvironment) {
        Intrinsics.checkNotNullParameter(dynamicLinkEnvironment, "");
        this.IsEnabledMessageCompanion = dynamicLinkEnvironment;
    }

    @Override // br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironment
    public final DynamicLinkEnvironment IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        DynamicLinkEnvironment dynamicLinkEnvironment = this.IsEnabledMessageCompanion;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return dynamicLinkEnvironment;
    }
}
