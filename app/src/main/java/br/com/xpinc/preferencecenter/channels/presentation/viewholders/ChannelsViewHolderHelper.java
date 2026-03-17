package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterChannelBinding;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterDescriptionBinding;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBinding;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterTitleBinding;
import com.xpinc.soma.infoview.SomaInfoView;
import com.xpinc.soma.typography.LinkText;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u001bJ\u0017\u0010\u0018\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u001dJ+\u0010\u0012\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0012\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J)\u0010!\u001a\u00028\u0000\"\b\b\u0000\u0010$*\u00020#2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010&J\u001d\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010$*\u00020'*\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010(J\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010$*\u00020'*\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010(J\u001d\u0010\u0012\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0)¢\u0006\u0004\b\u0012\u0010*J\u001d\u0010\u0015\u001a\u00020+2\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0)¢\u0006\u0004\b\u0015\u0010,"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelsViewHolderHelper;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "p2", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "ColorUtils", "(Landroid/view/ViewGroup;ILkotlin/jvm/functions/Function1;)Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/SelectAllViewHolder;", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/SelectAllViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/TitleViewHolder;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/TitleViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/DescriptionViewHolder;", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/DescriptionViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelViewHolder;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/SingleChannelViewHolder;", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/SingleChannelViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/DialogCardViewHolder;", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/DialogCardViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/LinkTextViewHolder;", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/LinkTextViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/InvisibleViewHolder;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/InvisibleViewHolder;", "Landroidx/databinding/ViewDataBinding;", "T", "Landroid/content/Context;", "(Landroid/content/Context;I)Landroidx/databinding/ViewDataBinding;", "Landroid/view/View;", "(Landroid/view/View;)Landroid/view/View;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)I", "", "(Lkotlin/reflect/KClass;)Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChannelsViewHolderHelper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<KClass<? extends PreferenceCenterDataVO>> FlutterError = CollectionsKt.listOf((Object[]) new KClass[]{Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelItem.class), Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelItemSingleChannel.class)});
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i4;
        int i9 = ~i3;
        int i10 = (~(i7 | i8 | i9)) | (~(i5 | i4));
        int i11 = ~(i3 | i4);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i4);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i5 + i4 + i + (1349231875 * i6) + (1735201104 * i2);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i5) + 1558183936 + (237349861 * i4) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i) + ((-1337982976) * i6) + (469762048 * i2) + (1272971264 * i16);
        int i18 = ((i5 * 236314795) - 374860141) + (i4 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i * 236313959) + (i6 * (-66979019)) + (i2 * (-1872492752)) + (i16 * (-417333248));
        boolean z = false;
        if (i17 + (i18 * i18 * 639631360) == 1) {
            ViewGroup viewGroup = (ViewGroup) objArr[1];
            Function1 function1 = (Function1) objArr[2];
            int i19 = 2 % 2;
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ChannelViewHolder channelViewHolder = new ChannelViewHolder((ItemPreferenceCenterChannelBinding) IsEnabledMessageCompanion(context, R.layout.IsEnabledMessage), function1);
            int i20 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i20 % 128;
            int i21 = i20 % 2;
            return channelViewHolder;
        }
        KClass kClass = (KClass) objArr[0];
        int i22 = 2 % 2;
        int i23 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i23 % 128;
        int i24 = i23 % 2;
        Intrinsics.checkNotNullParameter(kClass, "");
        if (FlutterError.indexOf(kClass) >= 0) {
            int i25 = IsEnabledMessage + 33;
            int i26 = i25 % 128;
            IsEnabledMessageCompanion = i26;
            int i27 = i25 % 2;
            int i28 = i26 + 43;
            IsEnabledMessage = i28 % 128;
            if (i28 % 2 == 0) {
                int i29 = 5 / 2;
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final PreferenceCenterChannelsAdapter.ChannelsViewHolder ColorUtils(ViewGroup p0, int p1, Function1<? super PreferenceCenterDataVO, Unit> p2) {
        ChannelViewHolder channelViewHolderColorUtilsCompanion;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        switch (p1) {
            case 0:
                return ColorUtils(p0, p2);
            case 1:
                return IsEnabledMessage(p0);
            case 2:
                return FlutterError(p0);
            case 3:
                int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
                channelViewHolderColorUtilsCompanion = (ChannelViewHolder) ColorUtils(com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this, p0, p2}, -381184691, 381184692, com.xpinc.soma.progress.R.ColorUtilsCompanion());
                i = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i % 128;
                break;
            case 4:
                return FlutterError(p0, p2);
            case 5:
                channelViewHolderColorUtilsCompanion = ColorUtilsCompanion(p0);
                i = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i % 128;
                break;
            case 6:
                return IsEnabledMessage(p0, p2);
            case 7:
                return IsEnabledMessageCompanion(p0);
            default:
                return IsEnabledMessageCompanion(p0);
        }
        int i3 = i % 2;
        return channelViewHolderColorUtilsCompanion;
    }

    private final SelectAllViewHolder ColorUtils(ViewGroup p0, Function1<? super PreferenceCenterDataVO, Unit> p1) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SelectAllViewHolder selectAllViewHolder = new SelectAllViewHolder((ItemPreferenceCenterBellBinding) IsEnabledMessageCompanion(context, R.layout.FlutterError), p1);
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return selectAllViewHolder;
    }

    private final TitleViewHolder IsEnabledMessage(ViewGroup p0) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        TitleViewHolder titleViewHolder = new TitleViewHolder((ItemPreferenceCenterTitleBinding) IsEnabledMessageCompanion(context, R.layout.Messages_gKt));
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return titleViewHolder;
    }

    private final DescriptionViewHolder FlutterError(ViewGroup p0) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        DescriptionViewHolder descriptionViewHolder = new DescriptionViewHolder((ItemPreferenceCenterDescriptionBinding) IsEnabledMessageCompanion(context, R.layout.ColorUtils));
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return descriptionViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final SingleChannelViewHolder FlutterError(ViewGroup p0, Function1<? super PreferenceCenterDataVO, Unit> p1) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SingleChannelViewHolder singleChannelViewHolder = new SingleChannelViewHolder((ItemPreferenceCenterSingleChannelBinding) IsEnabledMessageCompanion(context, R.layout.IsEnabledMessageCompanion), p1);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleChannelViewHolder;
    }

    private static DialogCardViewHolder ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        DialogCardViewHolder dialogCardViewHolder = new DialogCardViewHolder((SomaInfoView) FlutterError(new SomaInfoView(context, null, 0, 0, 14, null)));
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return dialogCardViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static LinkTextViewHolder IsEnabledMessage(ViewGroup p0, Function1<? super PreferenceCenterDataVO, Unit> p1) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        LinkTextViewHolder linkTextViewHolder = new LinkTextViewHolder((LinkText) FlutterError(new LinkText(context, null, 0, 0, 14, null)), p1);
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return linkTextViewHolder;
    }

    private static InvisibleViewHolder IsEnabledMessageCompanion(ViewGroup p0) {
        int i = 2 % 2;
        InvisibleViewHolder invisibleViewHolder = new InvisibleViewHolder(new View(p0.getContext()));
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return invisibleViewHolder;
    }

    private static <T extends ViewDataBinding> T IsEnabledMessageCompanion(Context p0, int p1) {
        T t;
        View root;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            t = (T) DataBindingUtil.inflate(LayoutInflater.from(p0), p1, null, true);
            root = t.getRoot();
        } else {
            t = (T) DataBindingUtil.inflate(LayoutInflater.from(p0), p1, null, false);
            root = t.getRoot();
        }
        IsEnabledMessage(root);
        Intrinsics.checkNotNullExpressionValue(t, "");
        int i3 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return t;
        }
        throw null;
    }

    private static <T extends View> T IsEnabledMessage(T t) {
        int i = 2 % 2;
        t.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return t;
    }

    private static <T extends View> T FlutterError(T t) {
        int i = 2 % 2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins((int) t.getResources().getDimension(R.dimen.FlutterError), (int) t.getResources().getDimension(R.dimen.ColorUtilsCompanion), (int) t.getResources().getDimension(R.dimen.FlutterError), (int) t.getResources().getDimension(R.dimen.IsEnabledMessageCompanion));
        t.setLayoutParams(marginLayoutParams);
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return t;
        }
        throw null;
    }

    public static int IsEnabledMessage(KClass<? extends PreferenceCenterDataVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelSelectAll.class));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelSelectAll.class))) {
            return 0;
        }
        if (Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelTitle.class))) {
            return 1;
        }
        if (Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelDescription.class))) {
            int i3 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return 2;
        }
        if (Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelItem.class))) {
            return 3;
        }
        if (Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelItemSingleChannel.class))) {
            return 4;
        }
        if (Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.PreferenceCenterDialogCard.class))) {
            return 5;
        }
        if (!Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.PreferenceCenterLinkText.class))) {
            Intrinsics.areEqual(p0, Reflection.getOrCreateKotlinClass(PreferenceCenterDataVO.ChannelItemInvisible.class));
            return 7;
        }
        int i5 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i5 % 128;
        return i5 % 2 != 0 ? 51 : 6;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelsViewHolderHelper$Companion;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 77;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 11 / 0;
        }
    }

    public static boolean FlutterError(KClass<? extends PreferenceCenterDataVO> p0) {
        Object[] objArr = {p0};
        return ((Boolean) ColorUtils(com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), objArr, -1746249244, 1746249244, com.xpinc.soma.progress.R.ColorUtilsCompanion())).booleanValue();
    }

    private final ChannelViewHolder ColorUtilsCompanion(ViewGroup p0, Function1<? super PreferenceCenterDataVO, Unit> p1) {
        Object[] objArr = {this, p0, p1};
        return (ChannelViewHolder) ColorUtils(com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), objArr, -381184691, 381184692, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }
}
