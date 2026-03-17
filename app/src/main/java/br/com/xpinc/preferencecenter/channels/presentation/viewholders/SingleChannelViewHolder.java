package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.view.View;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/SingleChannelViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterSingleChannelBinding;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "p1", "<init>", "(Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterSingleChannelBinding;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterSingleChannelBinding;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleChannelViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ItemPreferenceCenterSingleChannelBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<PreferenceCenterDataVO, Unit> ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleChannelViewHolder(ItemPreferenceCenterSingleChannelBinding itemPreferenceCenterSingleChannelBinding, Function1<? super PreferenceCenterDataVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(itemPreferenceCenterSingleChannelBinding, "");
        Intrinsics.checkNotNullParameter(function1, "");
        View root = itemPreferenceCenterSingleChannelBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        super(root);
        this.IsEnabledMessageCompanion = itemPreferenceCenterSingleChannelBinding;
        this.ColorUtilsCompanion = function1;
    }

    private static final void IsEnabledMessage(SingleChannelViewHolder singleChannelViewHolder, PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleChannelViewHolder, "");
            Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
            singleChannelViewHolder.ColorUtilsCompanion.invoke(preferenceCenterDataVO);
        } else {
            Intrinsics.checkNotNullParameter(singleChannelViewHolder, "");
            Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
            singleChannelViewHolder.ColorUtilsCompanion.invoke(preferenceCenterDataVO);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(final br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.IsEnabledMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            boolean r1 = r5 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel
            r2 = 42
            int r2 = r2 / 0
            if (r1 == 0) goto L3a
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            boolean r1 = r5 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel
            if (r1 == 0) goto L3a
        L23:
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.FlutterError
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L36
            r1 = r5
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelItemSingleChannel r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel) r1
            r2 = 33
            int r2 = r2 / 0
            goto L3b
        L36:
            r1 = r5
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelItemSingleChannel r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel) r1
            goto L3b
        L3a:
            r1 = 0
        L3b:
            if (r1 == 0) goto L77
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBinding r2 = r4.IsEnabledMessageCompanion
            com.xpinc.soma.typography.SomaTextView r2 = r2.IsEnabledMessage
            java.lang.String r3 = r1.getTitle()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r2.setText(r3)
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBinding r2 = r4.IsEnabledMessageCompanion
            com.xpinc.soma.typography.SomaTextView r2 = r2.ColorUtils
            java.lang.String r3 = r1.getDescription()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r2.setText(r3)
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBinding r2 = r4.IsEnabledMessageCompanion
            com.xpinc.soma.toggles.SomaCheckBox r2 = r2.FlutterError
            boolean r1 = r1.isEnabled()
            r2.setChecked(r1)
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBinding r1 = r4.IsEnabledMessageCompanion
            com.xpinc.soma.toggles.SomaCheckBox r1 = r1.FlutterError
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder$$ExternalSyntheticLambda0
            r2.<init>()
            r1.setOnClickListener(r2)
            int r5 = br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.FlutterError
            int r5 = r5 + 125
            int r1 = r5 % 128
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.viewholders.SingleChannelViewHolder.ColorUtils(br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO):void");
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SingleChannelViewHolder singleChannelViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(singleChannelViewHolder, preferenceCenterDataVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(SingleChannelViewHolder singleChannelViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(singleChannelViewHolder, preferenceCenterDataVO, view);
        int i4 = IsEnabledMessageCompanion + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
