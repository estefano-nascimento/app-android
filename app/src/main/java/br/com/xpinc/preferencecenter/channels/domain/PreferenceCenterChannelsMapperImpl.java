package br.com.xpinc.preferencecenter.channels.domain;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateRequest;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannels;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0007\u0010\u0014J\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0014J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00160\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00160\tH\u0002¢\u0006\u0004\b\u0007\u0010\u0010J\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0014J\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u000b\u0010\u0014J\u001d\u0010\r\u001a\u00020\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u0019J/\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001a2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u001cJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u001eJ\u0017\u0010\u0007\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u0007\u0010 J\u0017\u0010\u0012\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u0012\u0010\"J\u0017\u0010\u0012\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020#H\u0002¢\u0006\u0004\b\u0012\u0010$"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapperImpl;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "p0", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;)Ljava/util/List;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterItems;", "(Ljava/util/List;)Ljava/util/List;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Z", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterItems;)Ljava/util/List;", "ColorUtils", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannel;", "Messages_gKt", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "(Ljava/util/List;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "Lkotlin/Pair;", "", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)Lkotlin/Pair;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItem;", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItem;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemSingleChannel;", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemSingleChannel;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemInvisible;", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemInvisible;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsMapperImpl implements PreferenceCenterChannelsMapper {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i6);
        int i11 = (~i6) | i7;
        int i12 = i10 | (~(i11 | i2));
        int i13 = (~(i6 | i7)) | (~i9);
        int i14 = (~i11) | (~(i8 | i4));
        int i15 = i4 + i2 + i + (783392123 * i5) + ((-786872706) * i3);
        int i16 = i15 * i15;
        int i17 = ((-1525980173) * i4) + 1729888256 + (218870266 * i2) + (i12 * 1744850439) + ((-805266418) * i13) + (1744850439 * i14) + (1963720704 * i) + ((-1731985408) * i5) + ((-471334912) * i3) + ((-600899584) * i16);
        int i18 = (i4 * 375823119) + 1642083618 + (i2 * 375823682) + (i12 * 563) + (i13 * 1126) + (i14 * 563) + (i * 375824245) + (i5 * (-117547465)) + (i3 * 763984278) + (i16 * (-763691008));
        int i19 = i17 + (i18 * i18 * 1830354944);
        return i19 != 1 ? i19 != 2 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public PreferenceCenterChannelsMapperImpl() {
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapper
    public final PreferenceCenterChannelsVO IsEnabledMessage(PreferenceCenterChannels p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PreferenceCenterChannelsVO preferenceCenterChannelsVO = new PreferenceCenterChannelsVO(p0.getScreenTitle(), p0.getExhibitionType(), p0.getModal(), ColorUtilsCompanion(p0));
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterChannelsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final List<PreferenceCenterDataVO> ColorUtilsCompanion(PreferenceCenterChannels p0) {
        List<PreferenceCenterDataVO> listMutableListOf;
        Object objIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            PreferenceCenterDataVO[] preferenceCenterDataVOArr = new PreferenceCenterDataVO[0];
            int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
            preferenceCenterDataVOArr[1] = (PreferenceCenterDataVO) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 1592955142, new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), -1592955141, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage);
            listMutableListOf = CollectionsKt.mutableListOf(preferenceCenterDataVOArr);
            objIsEnabledMessageCompanion = IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 524796834, new Object[]{this, p0.getItems()}, FinanceStringExtKt.IsEnabledMessage(), -524796834, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
        } else {
            int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
            listMutableListOf = CollectionsKt.mutableListOf((PreferenceCenterDataVO) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 1592955142, new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), -1592955141, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage2));
            objIsEnabledMessageCompanion = IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 524796834, new Object[]{this, p0.getItems()}, FinanceStringExtKt.IsEnabledMessage(), -524796834, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
        }
        listMutableListOf.addAll((List) objIsEnabledMessageCompanion);
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return listMutableListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PreferenceCenterChannelsMapperImpl preferenceCenterChannelsMapperImpl = (PreferenceCenterChannelsMapperImpl) objArr[0];
        PreferenceCenterChannels preferenceCenterChannels = (PreferenceCenterChannels) objArr[1];
        int i = 2 % 2;
        PreferenceCenterDataVO.ChannelSelectAll channelSelectAll = new PreferenceCenterDataVO.ChannelSelectAll(preferenceCenterChannels.getSelectAll().getTitle(), preferenceCenterChannels.getSelectAll().getDescription(), preferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion(preferenceCenterChannels.getItems()), preferenceCenterChannels.getSelectAll().getAnalyticsKey());
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return channelSelectAll;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PreferenceCenterChannelsMapperImpl preferenceCenterChannelsMapperImpl = (PreferenceCenterChannelsMapperImpl) objArr[0];
        int i = 2 % 2;
        List list = (List) objArr[1];
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<PreferenceCenterDataVO> listIsEnabledMessage = preferenceCenterChannelsMapperImpl.IsEnabledMessage((PreferenceCenterItems) it.next());
            if (listIsEnabledMessage != null) {
                int i2 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(listIsEnabledMessage);
            }
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        int i4 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return listFlatten;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final boolean IsEnabledMessageCompanion(List<PreferenceCenterItems> p0) {
        int i = 2 % 2;
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        List list = (List) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 524796834, new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), -524796834, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PreferenceCenterDataVO preferenceCenterDataVO = (PreferenceCenterDataVO) obj;
            if ((preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItem) || (preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItemSingleChannel) || (preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItemInvisible)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            int i2 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((PreferenceCenterDataVO) it.next()).isEnabled()) {
                    int i4 = IsEnabledMessage + 111;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[PHI: r1
      0x0061: PHI (r1v14 java.lang.String) = (r1v4 java.lang.String), (r1v16 java.lang.String) binds: [B:8:0x0029, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r1 r4
      0x002b: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v16 java.lang.String) binds: [B:8:0x0029, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x002b: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:8:0x0029, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.List<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO> IsEnabledMessage(br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = -1385559944(0xffffffffad6a0878, float:-1.33032405E-11)
            if (r1 == 0) goto L21
            java.lang.String r1 = r7.getItemType()
            int r4 = r1.hashCode()
            r5 = 74
            int r5 = r5 / 0
            if (r4 == r3) goto L61
            goto L2b
        L21:
            java.lang.String r1 = r7.getItemType()
            int r4 = r1.hashCode()
            if (r4 == r3) goto L61
        L2b:
            r3 = 812631694(0x306fc68e, float:8.7229857E-10)
            if (r4 == r3) goto L54
            r3 = 1194187847(0x472ddc47, float:44508.277)
            if (r4 != r3) goto L69
            int r3 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage
            int r3 = r3 + 77
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            java.lang.String r3 = "linkText"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L69
            int r1 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 53
            int r3 = r1 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage = r3
            int r1 = r1 % r0
            java.util.List r7 = ColorUtilsCompanion(r7)
            goto L6f
        L54:
            java.lang.String r3 = "preferenceItem"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L69
            java.util.List r7 = r6.FlutterError(r7)
            goto L6f
        L61:
            java.lang.String r3 = "dialogCard"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L6b
        L69:
            r7 = r2
            goto L6f
        L6b:
            java.util.List r7 = IsEnabledMessageCompanion(r7)
        L6f:
            int r1 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 79
            int r3 = r1 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L7b
            return r7
        L7b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage(br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems):java.util.List");
    }

    private final List<PreferenceCenterDataVO> FlutterError(PreferenceCenterItems p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            p0.getData().getChannels();
            obj.hashCode();
            throw null;
        }
        List<PreferenceCenterChannel> channels = p0.getData().getChannels();
        if (channels == null || channels.isEmpty()) {
            int i3 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 0;
            }
            return null;
        }
        if (!Intrinsics.areEqual(p0.isVisible(), Boolean.TRUE)) {
            return Messages_gKt(p0.getData().getChannels());
        }
        int i5 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return ColorUtils(p0);
    }

    private static List<PreferenceCenterDataVO> ColorUtils(PreferenceCenterItems p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            p0.getData().getChannels();
            throw null;
        }
        List<PreferenceCenterChannel> channels = p0.getData().getChannels();
        if (channels == null || channels.isEmpty()) {
            return null;
        }
        String str = "";
        if (p0.getData().getChannels().size() <= 1) {
            String title = p0.getData().getTitle();
            String str2 = title == null ? "" : title;
            String description = p0.getData().getDescription();
            String str3 = description != null ? description : "";
            String id = ((PreferenceCenterChannel) CollectionsKt.first((List) p0.getData().getChannels())).getId();
            Boolean boolIsEnabled = ((PreferenceCenterChannel) CollectionsKt.first((List) p0.getData().getChannels())).isEnabled();
            return CollectionsKt.listOf(new PreferenceCenterDataVO.ChannelItemSingleChannel(str2, str3, id, boolIsEnabled != null ? boolIsEnabled.booleanValue() : false, ((PreferenceCenterChannel) CollectionsKt.first((List) p0.getData().getChannels())).getAnalyticsKey()));
        }
        List[] listArr = new List[3];
        String title2 = p0.getData().getTitle();
        if (title2 == null) {
            int i3 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            title2 = "";
        }
        listArr[0] = CollectionsKt.listOf(new PreferenceCenterDataVO.ChannelTitle(title2));
        String description2 = p0.getData().getDescription();
        if (description2 != null) {
            int i4 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str = description2;
        }
        listArr[1] = CollectionsKt.listOf(new PreferenceCenterDataVO.ChannelDescription(str));
        listArr[2] = IsEnabledMessage(p0.getData().getChannels());
        return CollectionsKt.flatten(CollectionsKt.listOf((Object[]) listArr));
    }

    private static List<PreferenceCenterDataVO> IsEnabledMessage(List<PreferenceCenterChannel> p0) {
        boolean zBooleanValue;
        PreferenceCenterDataVO.ChannelItem channelItem;
        int i = 2 % 2;
        List<PreferenceCenterChannel> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PreferenceCenterChannel preferenceCenterChannel : list) {
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (preferenceCenterChannel.getTitle() == null) {
                int i4 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                channelItem = null;
            } else {
                String title = preferenceCenterChannel.getTitle();
                Boolean boolIsEnabled = preferenceCenterChannel.isEnabled();
                if (boolIsEnabled != null) {
                    zBooleanValue = boolIsEnabled.booleanValue();
                } else {
                    int i6 = IsEnabledMessage + 97;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    zBooleanValue = false;
                }
                channelItem = new PreferenceCenterDataVO.ChannelItem(title, preferenceCenterChannel.getId(), zBooleanValue, preferenceCenterChannel.getAnalyticsKey());
            }
            arrayList.add(channelItem);
        }
        return CollectionsKt.filterNotNull(arrayList);
    }

    private static List<PreferenceCenterDataVO> IsEnabledMessageCompanion(PreferenceCenterItems p0) {
        int i = 2 % 2;
        List<PreferenceCenterDataVO> listListOf = CollectionsKt.listOf(new PreferenceCenterDataVO.PreferenceCenterDialogCard(p0.getData().getTitle(), p0.getData().getDescription(), p0.getData().getIcon()));
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }

    private static List<PreferenceCenterDataVO> ColorUtilsCompanion(PreferenceCenterItems p0) {
        int i = 2 % 2;
        if (p0.getData().getTitle() == null || p0.getData().getAction() == null) {
            int i2 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        List<PreferenceCenterDataVO> listListOf = CollectionsKt.listOf(new PreferenceCenterDataVO.PreferenceCenterLinkText(p0.getData().getTitle(), p0.getData().getAction()));
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return listListOf;
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapper
    public final PreferenceCenterChannelUpdateRequest FlutterError(List<? extends PreferenceCenterDataVO> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem = (PreferenceCenterChannelUpdateItem) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), -624429471, new Object[]{(PreferenceCenterDataVO) it.next()}, FinanceStringExtKt.IsEnabledMessage(), 624429473, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
            if (preferenceCenterChannelUpdateItem != null) {
                arrayList.add(preferenceCenterChannelUpdateItem);
            }
        }
        PreferenceCenterChannelUpdateRequest preferenceCenterChannelUpdateRequest = new PreferenceCenterChannelUpdateRequest(arrayList);
        int i3 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return preferenceCenterChannelUpdateRequest;
    }

    private static Pair<String, Boolean> IsEnabledMessageCompanion(PreferenceCenterDataVO p0) {
        PreferenceCenterDataVO.ChannelItemInvisible channelItemInvisible;
        String analyticsKey;
        Pair<String, Boolean> pair;
        int i = 2 % 2;
        Object obj = null;
        if (!(!(p0 instanceof PreferenceCenterDataVO.ChannelSelectAll))) {
            int i2 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PreferenceCenterDataVO.ChannelSelectAll channelSelectAll = (PreferenceCenterDataVO.ChannelSelectAll) p0;
            String analyticsKey2 = channelSelectAll.getAnalyticsKey();
            if (analyticsKey2 == null) {
                return null;
            }
            int i4 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return TuplesKt.to(analyticsKey2, Boolean.valueOf(channelSelectAll.isEnabled()));
            }
            TuplesKt.to(analyticsKey2, Boolean.valueOf(channelSelectAll.isEnabled()));
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof PreferenceCenterDataVO.ChannelItem) {
            PreferenceCenterDataVO.ChannelItem channelItem = (PreferenceCenterDataVO.ChannelItem) p0;
            String analyticsKey3 = channelItem.getAnalyticsKey();
            if (analyticsKey3 != null) {
                return TuplesKt.to(analyticsKey3, Boolean.valueOf(channelItem.isEnabled()));
            }
            return null;
        }
        if (!(p0 instanceof PreferenceCenterDataVO.ChannelItemSingleChannel)) {
            if (!(p0 instanceof PreferenceCenterDataVO.ChannelItemInvisible) || (analyticsKey = (channelItemInvisible = (PreferenceCenterDataVO.ChannelItemInvisible) p0).getAnalyticsKey()) == null) {
                return null;
            }
            return TuplesKt.to(analyticsKey, Boolean.valueOf(channelItemInvisible.isEnabled()));
        }
        int i5 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        PreferenceCenterDataVO.ChannelItemSingleChannel channelItemSingleChannel = (PreferenceCenterDataVO.ChannelItemSingleChannel) p0;
        String analyticsKey4 = channelItemSingleChannel.getAnalyticsKey();
        if (analyticsKey4 == null) {
            return null;
        }
        int i7 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            pair = TuplesKt.to(analyticsKey4, Boolean.valueOf(channelItemSingleChannel.isEnabled()));
            int i8 = 16 / 0;
        } else {
            pair = TuplesKt.to(analyticsKey4, Boolean.valueOf(channelItemSingleChannel.isEnabled()));
        }
        return pair;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        if ((r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if ((r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemInvisible) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        return IsEnabledMessageCompanion((br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemInvisible) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return IsEnabledMessageCompanion((br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if ((r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if ((r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r4 = IsEnabledMessage((br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem) r4);
        r0 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage + 25;
        br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion = r0 % 128;
        r0 = r0 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO r4 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L1b
            boolean r2 = r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem
            r3 = 65
            int r3 = r3 / r0
            if (r2 == 0) goto L2f
            goto L1f
        L1b:
            boolean r0 = r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem
            if (r0 == 0) goto L2f
        L1f:
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelItem r4 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem) r4
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem r4 = IsEnabledMessage(r4)
            int r0 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessage
            int r0 = r0 + 25
            int r2 = r0 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.IsEnabledMessageCompanion = r2
            int r0 = r0 % r1
            goto L47
        L2f:
            boolean r0 = r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel
            if (r0 == 0) goto L3a
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelItemSingleChannel r4 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel) r4
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem r4 = IsEnabledMessageCompanion(r4)
            goto L47
        L3a:
            boolean r0 = r4 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemInvisible
            r1 = 1
            if (r0 == r1) goto L41
            r4 = 0
            goto L47
        L41:
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelItemInvisible r4 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemInvisible) r4
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem r4 = IsEnabledMessageCompanion(r4)
        L47:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static PreferenceCenterChannelUpdateItem IsEnabledMessage(PreferenceCenterDataVO.ChannelItem p0) {
        int i = 2 % 2;
        PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem = new PreferenceCenterChannelUpdateItem(p0.getId(), p0.isEnabled());
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelUpdateItem;
    }

    private static PreferenceCenterChannelUpdateItem IsEnabledMessageCompanion(PreferenceCenterDataVO.ChannelItemSingleChannel p0) {
        int i = 2 % 2;
        PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem = new PreferenceCenterChannelUpdateItem(p0.getId(), p0.isEnabled());
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelUpdateItem;
    }

    private static PreferenceCenterChannelUpdateItem IsEnabledMessageCompanion(PreferenceCenterDataVO.ChannelItemInvisible p0) {
        int i = 2 % 2;
        PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem = new PreferenceCenterChannelUpdateItem(p0.getId(), p0.isEnabled());
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannelUpdateItem;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapperImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static List<PreferenceCenterDataVO> Messages_gKt(List<PreferenceCenterChannel> p0) {
        int i = 2 % 2;
        List<PreferenceCenterChannel> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                ((PreferenceCenterChannel) it.next()).isEnabled();
                throw null;
            }
            PreferenceCenterChannel preferenceCenterChannel = (PreferenceCenterChannel) it.next();
            Boolean boolIsEnabled = preferenceCenterChannel.isEnabled();
            arrayList.add(new PreferenceCenterDataVO.ChannelItemInvisible(preferenceCenterChannel.getId(), boolIsEnabled != null ? boolIsEnabled.booleanValue() : false, preferenceCenterChannel.getAnalyticsKey()));
        }
        return arrayList;
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapper
    public final List<Pair<String, Boolean>> ColorUtils(List<? extends PreferenceCenterDataVO> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion((PreferenceCenterDataVO) it.next());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Pair<String, Boolean> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion((PreferenceCenterDataVO) it.next());
            if (pairIsEnabledMessageCompanion != null) {
                int i3 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                arrayList.add(pairIsEnabledMessageCompanion);
            }
        }
        return arrayList;
    }

    private final List<PreferenceCenterDataVO> ColorUtilsCompanion(List<PreferenceCenterItems> p0) {
        return (List) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 524796834, new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), -524796834, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
    }

    private final PreferenceCenterDataVO FlutterError(PreferenceCenterChannels p0) {
        return (PreferenceCenterDataVO) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), 1592955142, new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), -1592955141, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
    }

    private static PreferenceCenterChannelUpdateItem ColorUtilsCompanion(PreferenceCenterDataVO p0) {
        return (PreferenceCenterChannelUpdateItem) IsEnabledMessageCompanion(FinanceStringExtKt.IsEnabledMessage(), -624429471, new Object[]{p0}, FinanceStringExtKt.IsEnabledMessage(), 624429473, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 41;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
