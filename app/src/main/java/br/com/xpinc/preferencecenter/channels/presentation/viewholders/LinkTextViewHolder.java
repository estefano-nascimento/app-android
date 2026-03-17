package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.view.View;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.LinkText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/LinkTextViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lcom/xpinc/soma/typography/LinkText;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "p1", "<init>", "(Lcom/xpinc/soma/typography/LinkText;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "ColorUtilsCompanion", "Lcom/xpinc/soma/typography/LinkText;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinkTextViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LinkText IsEnabledMessageCompanion;
    private final Function1<PreferenceCenterDataVO, Unit> IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LinkTextViewHolder(LinkText linkText, Function1<? super PreferenceCenterDataVO, Unit> function1) {
        super(linkText);
        Intrinsics.checkNotNullParameter(linkText, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = linkText;
        this.IsEnabledMessage = function1;
    }

    private static final void ColorUtilsCompanion(LinkTextViewHolder linkTextViewHolder, PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(linkTextViewHolder, "");
        Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
        linkTextViewHolder.IsEnabledMessage.invoke(preferenceCenterDataVO);
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    public final void ColorUtils(final PreferenceCenterDataVO p0) {
        PreferenceCenterDataVO.PreferenceCenterLinkText preferenceCenterLinkText;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof PreferenceCenterDataVO.PreferenceCenterLinkText) {
            preferenceCenterLinkText = (PreferenceCenterDataVO.PreferenceCenterLinkText) p0;
        } else {
            int i2 = ColorUtils + 117;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 3;
            }
            preferenceCenterLinkText = null;
        }
        if (preferenceCenterLinkText != null) {
            this.IsEnabledMessageCompanion.setText(preferenceCenterLinkText.getTitle());
            this.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.preferencecenter.channels.presentation.viewholders.LinkTextViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 3;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    LinkTextViewHolder linkTextViewHolder = this.ColorUtils;
                    if (i6 != 0) {
                        LinkTextViewHolder.ColorUtilsCompanion(linkTextViewHolder, p0, view);
                    } else {
                        LinkTextViewHolder.ColorUtilsCompanion(linkTextViewHolder, p0, view);
                        int i7 = 89 / 0;
                    }
                }
            });
            int i4 = IsEnabledMessageCompanion + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessageCompanion + 83;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ void FlutterError(LinkTextViewHolder linkTextViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(linkTextViewHolder, preferenceCenterDataVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 75;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(LinkTextViewHolder linkTextViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(linkTextViewHolder, preferenceCenterDataVO, view);
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
