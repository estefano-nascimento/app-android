package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.view.View;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterChannelBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterChannelBinding;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "p1", "<init>", "(Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterChannelBinding;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "IsEnabledMessage", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterChannelBinding;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChannelViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<PreferenceCenterDataVO, Unit> IsEnabledMessageCompanion;
    private final ItemPreferenceCenterChannelBinding IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelViewHolder(ItemPreferenceCenterChannelBinding itemPreferenceCenterChannelBinding, Function1<? super PreferenceCenterDataVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(itemPreferenceCenterChannelBinding, "");
        Intrinsics.checkNotNullParameter(function1, "");
        View root = itemPreferenceCenterChannelBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        super(root);
        this.IsEnabledMessage = itemPreferenceCenterChannelBinding;
        this.IsEnabledMessageCompanion = function1;
    }

    private static final void ColorUtilsCompanion(ChannelViewHolder channelViewHolder, PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(channelViewHolder, "");
        Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
        channelViewHolder.IsEnabledMessageCompanion.invoke(preferenceCenterDataVO);
        int i4 = ColorUtils + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    public final void ColorUtils(final PreferenceCenterDataVO p0) {
        PreferenceCenterDataVO.ChannelItem channelItem;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof PreferenceCenterDataVO.ChannelItem) {
            channelItem = (PreferenceCenterDataVO.ChannelItem) p0;
        } else {
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            channelItem = null;
        }
        if (channelItem != null) {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setText(channelItem.getText());
            this.IsEnabledMessage.ColorUtils.setChecked(channelItem.isEnabled());
            this.IsEnabledMessage.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.preferencecenter.channels.presentation.viewholders.ChannelViewHolder$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessage + 53;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        ChannelViewHolder.IsEnabledMessage(this.ColorUtils, p0, view);
                        throw null;
                    }
                    ChannelViewHolder.IsEnabledMessage(this.ColorUtils, p0, view);
                    int i8 = FlutterError + 33;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                }
            });
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void FlutterError(ChannelViewHolder channelViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(channelViewHolder, preferenceCenterDataVO);
                Callback.onClick_exit();
                throw null;
            }
            ColorUtilsCompanion(channelViewHolder, preferenceCenterDataVO);
            Callback.onClick_exit();
            int i4 = ColorUtils + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ChannelViewHolder channelViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(channelViewHolder, preferenceCenterDataVO, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
    }
}
