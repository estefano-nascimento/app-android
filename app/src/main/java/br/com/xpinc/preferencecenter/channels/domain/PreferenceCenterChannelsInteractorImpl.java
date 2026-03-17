package br.com.xpinc.preferencecenter.channels.domain;

import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepository;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannels;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\f\u001a\u00020\u00132\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0018J/\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u00190\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u001cR\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractorImpl;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractor;", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;", "p0", "", "p1", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;", "p2", "<init>", "(Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;Ljava/lang/String;Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Completable;", "", "ColorUtilsCompanion", "(Ljava/util/List;)Z", "IsEnabledMessage", "(ZLbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "Lkotlin/Pair;", "FlutterError", "(Ljava/util/List;)Ljava/util/List;", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)Z", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;", "Ljava/lang/String;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsInteractorImpl implements PreferenceCenterChannelsInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PreferenceCenterChannelsRepository FlutterError;
    private final PreferenceCenterChannelsMapper IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = (~(i7 | i8 | i3)) | (~(i2 | i | i3));
        int i10 = ~i3;
        int i11 = (~(i8 | i2)) | (~(i8 | i10));
        int i12 = (~(i3 | i)) | (~(i7 | i10));
        int i13 = i2 + i + i5 + ((-564018846) * i6) + (483938512 * i4);
        int i14 = i13 * i13;
        int i15 = (1473915126 * i2) + 752877568 + ((-1516524009) * i) + (996813045 * i9) + (1993626090 * i11) + ((-996813045) * i12) + (477102080 * i5) + (1390411776 * i6) + (452984832 * i4) + ((-1135738880) * i14);
        int i16 = ((i2 * 1456092922) - 824780772) + (i * 1456095553) + (i9 * (-877)) + (i11 * (-1754)) + (i12 * 877) + (i5 * 1456093799) + (i6 * 578355822) + (i4 * 1098359728) + (i14 * 1868693504);
        return i15 + ((i16 * i16) * 2110914560) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public PreferenceCenterChannelsInteractorImpl(PreferenceCenterChannelsRepository preferenceCenterChannelsRepository, String str, PreferenceCenterChannelsMapper preferenceCenterChannelsMapper) {
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsRepository, "");
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsMapper, "");
        this.FlutterError = preferenceCenterChannelsRepository;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = preferenceCenterChannelsMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r1
      0x0021: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v13 java.lang.String) binds: [B:8:0x001f, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> IsEnabledMessageCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.FlutterError
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1b
            java.lang.String r1 = r5.ColorUtils
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r3 = 50
            int r3 = r3 / 0
            if (r1 == 0) goto L4a
            goto L21
        L1b:
            java.lang.String r1 = r5.ColorUtils
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L4a
        L21:
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L4a
            br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepository r1 = r5.FlutterError
            java.lang.String r3 = r5.ColorUtils
            io.reactivex.Single r1 = r1.IsEnabledMessageCompanion(r3)
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl$$ExternalSyntheticLambda1 r3 = new br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl$$ExternalSyntheticLambda1
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl$$ExternalSyntheticLambda0 r4 = new br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl$$ExternalSyntheticLambda0
            r4.<init>()
            r3.<init>()
            io.reactivex.Single r1 = r1.map(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.FlutterError
            int r2 = r2 + 59
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.IsEnabledMessage = r3
            int r2 = r2 % r0
            return r1
        L4a:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Preference Center Channels - No ID"
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            io.reactivex.Single r0 = io.reactivex.Single.error(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.IsEnabledMessageCompanion():io.reactivex.Single");
    }

    private static final PreferenceCenterChannelsVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        PreferenceCenterChannelsVO preferenceCenterChannelsVO = (PreferenceCenterChannelsVO) function1.invoke(obj);
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterChannelsVO;
    }

    private static final PreferenceCenterChannelsVO ColorUtils(PreferenceCenterChannelsInteractorImpl preferenceCenterChannelsInteractorImpl, PreferenceCenterChannels preferenceCenterChannels) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterChannelsInteractorImpl, "");
            Intrinsics.checkNotNullParameter(preferenceCenterChannels, "");
            return preferenceCenterChannelsInteractorImpl.IsEnabledMessageCompanion.IsEnabledMessage(preferenceCenterChannels);
        }
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsInteractorImpl, "");
        Intrinsics.checkNotNullParameter(preferenceCenterChannels, "");
        preferenceCenterChannelsInteractorImpl.IsEnabledMessageCompanion.IsEnabledMessage(preferenceCenterChannels);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PreferenceCenterChannelsInteractorImpl preferenceCenterChannelsInteractorImpl = (PreferenceCenterChannelsInteractorImpl) objArr[0];
        List<? extends PreferenceCenterDataVO> list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Completable completableIsEnabledMessageCompanion = preferenceCenterChannelsInteractorImpl.FlutterError.IsEnabledMessageCompanion(preferenceCenterChannelsInteractorImpl.IsEnabledMessageCompanion.FlutterError(list));
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return completableIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static boolean ColorUtilsCompanion(List<? extends PreferenceCenterDataVO> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : p0) {
            PreferenceCenterDataVO preferenceCenterDataVO = (PreferenceCenterDataVO) obj;
            if (!(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItem)) {
                int i2 = IsEnabledMessage + 73;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                if (!(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItemSingleChannel) && !(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItemInvisible)) {
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (!ColorUtilsCompanion((PreferenceCenterDataVO) it.next())) {
                int i4 = IsEnabledMessage + 61;
                int i5 = i4 % 128;
                FlutterError = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 107;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(java.util.List<? extends br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r1 = r6 instanceof java.util.Collection
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == r2) goto L32
            int r1 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.IsEnabledMessage
            int r1 = r1 + 55
            int r4 = r1 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.FlutterError = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L29
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r4 = 64
            int r4 = r4 / r3
            if (r1 == 0) goto L32
            goto L4a
        L29:
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == r2) goto L4a
        L32:
            java.util.Iterator r6 = r6.iterator()
        L36:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r6.next()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO) r1
            boolean r1 = ColorUtilsCompanion(r1)
            if (r1 == 0) goto L36
            r6 = r2
            goto L4b
        L4a:
            r6 = r3
        L4b:
            r6 = r6 ^ r2
            int r1 = br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.FlutterError
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5a
            r0 = 89
            int r0 = r0 / r3
        L5a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl.IsEnabledMessageCompanion(java.util.List):boolean");
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor
    public final List<Pair<String, Boolean>> FlutterError(List<? extends PreferenceCenterDataVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 36 / 0;
        return this.IsEnabledMessageCompanion.ColorUtils(p0);
    }

    private static boolean ColorUtilsCompanion(PreferenceCenterDataVO p0) {
        int i = 2 % 2;
        if (!(p0 instanceof PreferenceCenterDataVO.ChannelItem)) {
            int i2 = IsEnabledMessage + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                boolean z = p0 instanceof PreferenceCenterDataVO.ChannelItemSingleChannel;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!(p0 instanceof PreferenceCenterDataVO.ChannelItemSingleChannel) && !(p0 instanceof PreferenceCenterDataVO.ChannelItemInvisible)) {
                return false;
            }
        }
        boolean zIsEnabled = p0.isEnabled();
        int i3 = FlutterError + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsEnabled;
        }
        int i4 = 4 % 4;
        return zIsEnabled;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        PreferenceCenterChannelsVO preferenceCenterChannelsVO = (PreferenceCenterChannelsVO) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsVO, "");
        List<PreferenceCenterDataVO> items = preferenceCenterChannelsVO.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            int i2 = FlutterError + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PreferenceCenterDataVO preferenceCenterDataVO = (PreferenceCenterDataVO) obj;
            if (!(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItem) && !(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItemSingleChannel)) {
                int i4 = FlutterError;
                int i5 = i4 + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                if (!(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelItemInvisible)) {
                    int i7 = i4 + 117;
                    IsEnabledMessage = i7 % 128;
                    if (i7 % 2 != 0) {
                        boolean z = preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelSelectAll;
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    if (!(preferenceCenterDataVO instanceof PreferenceCenterDataVO.ChannelSelectAll)) {
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            int i8 = FlutterError + 115;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            ((PreferenceCenterDataVO) it.next()).setEnabled(zBooleanValue);
            arrayList3.add(Unit.INSTANCE);
            int i10 = FlutterError + 43;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        return preferenceCenterChannelsVO;
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor
    public final PreferenceCenterChannelsVO ColorUtilsCompanion(PreferenceCenterDataVO p0, PreferenceCenterChannelsVO p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        List<PreferenceCenterDataVO> items = p1.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (((PreferenceCenterDataVO) obj) == p0) {
                arrayList.add(obj);
                int i2 = IsEnabledMessage + 39;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((PreferenceCenterDataVO) it.next()).setEnabled(true ^ p0.isEnabled());
            arrayList3.add(Unit.INSTANCE);
        }
        if (ColorUtilsCompanion(p1.getItems())) {
            List<PreferenceCenterDataVO> items2 = p1.getItems();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : items2) {
                if (obj2 instanceof PreferenceCenterDataVO.ChannelSelectAll) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                int i4 = FlutterError + 35;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                ((PreferenceCenterDataVO.ChannelSelectAll) it2.next()).setEnabled(true);
                arrayList6.add(Unit.INSTANCE);
            }
        } else {
            List<PreferenceCenterDataVO> items3 = p1.getItems();
            ArrayList arrayList7 = new ArrayList();
            Iterator<T> it3 = items3.iterator();
            int i6 = FlutterError + 51;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            while (it3.hasNext()) {
                int i8 = FlutterError + 91;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    boolean z = it3.next() instanceof PreferenceCenterDataVO.ChannelSelectAll;
                    throw null;
                }
                Object next = it3.next();
                if (next instanceof PreferenceCenterDataVO.ChannelSelectAll) {
                    arrayList7.add(next);
                }
            }
            ArrayList arrayList8 = arrayList7;
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
            Iterator it4 = arrayList8.iterator();
            while (it4.hasNext()) {
                ((PreferenceCenterDataVO.ChannelSelectAll) it4.next()).setEnabled(false);
                arrayList9.add(Unit.INSTANCE);
            }
        }
        return p1;
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor
    public final Completable ColorUtils(List<? extends PreferenceCenterDataVO> p0) {
        return (Completable) ColorUtilsCompanion(-2089362037, 2089362038, new Object[]{this, p0}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    @Override // br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor
    public final PreferenceCenterChannelsVO IsEnabledMessage(boolean p0, PreferenceCenterChannelsVO p1) {
        return (PreferenceCenterChannelsVO) ColorUtilsCompanion(-1790871494, 1790871494, new Object[]{this, Boolean.valueOf(p0), p1}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    public static /* synthetic */ PreferenceCenterChannelsVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        PreferenceCenterChannelsVO preferenceCenterChannelsVOColorUtils = ColorUtils(function1, obj);
        int i3 = IsEnabledMessage + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return preferenceCenterChannelsVOColorUtils;
    }

    public static /* synthetic */ PreferenceCenterChannelsVO IsEnabledMessage(PreferenceCenterChannelsInteractorImpl preferenceCenterChannelsInteractorImpl, PreferenceCenterChannels preferenceCenterChannels) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsVO preferenceCenterChannelsVOColorUtils = ColorUtils(preferenceCenterChannelsInteractorImpl, preferenceCenterChannels);
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        int i5 = IsEnabledMessage + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return preferenceCenterChannelsVOColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
