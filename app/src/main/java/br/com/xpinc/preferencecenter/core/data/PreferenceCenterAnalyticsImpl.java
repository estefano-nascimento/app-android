package br.com.xpinc.preferencecenter.core.data;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.preferencecenter.core.extensions.StringExtKt;
import com.google.android.play.core.integrity.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\n\u001a\u00020\t2\u001a\u0010\u0003\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000f0\u000eH\u0002¢\u0006\u0004\b\n\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0015J!\u0010\u0012\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0011\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0011\u0010\u0017J)\u0010\u0018\u001a\u00020\t2\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00160\u000f0\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0012\u0010\u0019R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalyticsImpl;", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lkotlin/Pair;", "(Ljava/util/List;)V", "FlutterError", "IsEnabledMessage", "", "(Ljava/lang/Throwable;)V", "()V", "", "(Ljava/lang/String;Z)V", "IsEnabledMessageCompanion", "(Z)Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterAnalyticsImpl implements PreferenceCenterAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final IAnalytics ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i2);
        int i9 = ~i5;
        int i10 = ~i2;
        int i11 = i8 | (~(i9 | i10 | i6));
        int i12 = (~(i2 | i9 | i6)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i5 + i6 + i + (563899752 * i4) + (667302295 * i3);
        int i15 = i14 * i14;
        int i16 = ((i5 * 1426164010) - 416808960) + (1426164010 * i6) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i) + ((-1270874112) * i4) + (1914175488 * i3) + ((-1995833344) * i15);
        int i17 = (i5 * (-901935710)) + 144807674 + (i6 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i * (-901935539)) + (i4 * 42244168) + (i3 * (-913566613)) + (i15 * (-1006501888));
        int i18 = i16 + (i17 * i17 * (-1006239744));
        return i18 != 1 ? i18 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public PreferenceCenterAnalyticsImpl(IAnalytics iAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtils = iAnalytics;
        this.FlutterError = iReporter;
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalyticsImpl$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 75;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    String str = p0;
                    Bundle bundle = (Bundle) obj;
                    if (i6 == 0) {
                        return PreferenceCenterAnalyticsImpl.ColorUtils(str, bundle);
                    }
                    PreferenceCenterAnalyticsImpl.ColorUtils(str, bundle);
                    throw null;
                }
            });
            int i4 = FlutterError + 9;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
        }
    }

    private static final Unit IsEnabledMessage(String str, Bundle bundle) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("central_de_preferencias", StringExtKt.FlutterError(str));
            unit = Unit.INSTANCE;
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("central_de_preferencias", StringExtKt.FlutterError(str));
            unit = Unit.INSTANCE;
        }
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PreferenceCenterAnalyticsImpl preferenceCenterAnalyticsImpl = (PreferenceCenterAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            int i4 = i2 + 67;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if (str2 != null) {
                preferenceCenterAnalyticsImpl.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalyticsImpl$$ExternalSyntheticLambda2
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i6 = 2 % 2;
                        int i7 = IsEnabledMessage + 117;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        String str3 = str;
                        if (i8 != 0) {
                            return PreferenceCenterAnalyticsImpl.IsEnabledMessage(str3, str2, (Bundle) obj);
                        }
                        PreferenceCenterAnalyticsImpl.IsEnabledMessage(str3, str2, (Bundle) obj);
                        throw null;
                    }
                });
            }
        }
        return null;
    }

    private static final Unit FlutterError(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString(StringExtKt.FlutterError(str), StringExtKt.FlutterError(str2));
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString(StringExtKt.FlutterError(str), StringExtKt.FlutterError(str2));
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(final List<Pair<String, String>> p0) {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("resultado_personalizado", new Function1() { // from class: br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {p0, (Bundle) obj};
                Unit unit = (Unit) PreferenceCenterAnalyticsImpl.FlutterError(f.FlutterError(), f.FlutterError(), f.FlutterError(), objArr, f.FlutterError(), 913360304, -913360304);
                int i5 = ColorUtilsCompanion + 103;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(List list, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Pair pair = (Pair) it.next();
            String str = (String) pair.getSecond();
            if (str != null) {
                bundle.putString(StringExtKt.FlutterError((CharSequence) pair.getFirst()), StringExtKt.FlutterError(str));
                int i5 = FlutterError + 5;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void FlutterError(String p0) {
        String strFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (p0 != null) {
            strFlutterError = StringExtKt.FlutterError(p0);
        } else {
            int i5 = i3 + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            strFlutterError = null;
        }
        int iFlutterError = f.FlutterError();
        FlutterError(f.FlutterError(), iFlutterError, f.FlutterError(), new Object[]{this, strFlutterError, "sucesso"}, f.FlutterError(), -384743436, 384743437);
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        String strFlutterError = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            strFlutterError = StringExtKt.FlutterError(p0);
        } else {
            int i4 = i2 + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int iFlutterError = f.FlutterError();
        FlutterError(f.FlutterError(), iFlutterError, f.FlutterError(), new Object[]{this, strFlutterError, "erro_tente_novamente"}, f.FlutterError(), -384743436, 384743437);
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.FlutterError(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.FlutterError(p0);
            int i3 = 88 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PreferenceCenterAnalyticsImpl preferenceCenterAnalyticsImpl = (PreferenceCenterAnalyticsImpl) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int iFlutterError = f.FlutterError();
            FlutterError(f.FlutterError(), iFlutterError, f.FlutterError(), new Object[]{preferenceCenterAnalyticsImpl, "erro_geral", "central_de_preferencias_atualizar"}, f.FlutterError(), -384743436, 384743437);
            return null;
        }
        int iFlutterError2 = f.FlutterError();
        FlutterError(f.FlutterError(), iFlutterError2, f.FlutterError(), new Object[]{preferenceCenterAnalyticsImpl, "erro_geral", "central_de_preferencias_atualizar"}, f.FlutterError(), -384743436, 384743437);
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        String strFlutterError = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 != null) {
            strFlutterError = StringExtKt.FlutterError(p0);
        } else {
            int i3 = FlutterError + 55;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        StringBuilder sb = new StringBuilder("modal_");
        sb.append(p1);
        Object[] objArr = {this, strFlutterError, sb.toString()};
        FlutterError(f.FlutterError(), f.FlutterError(), f.FlutterError(), objArr, f.FlutterError(), -384743436, 384743437);
        int i5 = IsEnabledMessageCompanion + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void ColorUtils(String p0) {
        String strFlutterError;
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = FlutterError + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            strFlutterError = StringExtKt.FlutterError(p0);
        } else {
            int i4 = FlutterError + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            strFlutterError = null;
        }
        int iFlutterError = f.FlutterError();
        FlutterError(f.FlutterError(), iFlutterError, f.FlutterError(), new Object[]{this, strFlutterError, "salvar"}, f.FlutterError(), -384743436, 384743437);
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void FlutterError(String p0, boolean p1) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = IsEnabledMessageCompanion + 41;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtilsCompanion(CollectionsKt.listOf(TuplesKt.to(StringExtKt.FlutterError(p0), IsEnabledMessage(p1))));
                int i3 = IsEnabledMessageCompanion + 61;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            ColorUtilsCompanion(CollectionsKt.listOf(TuplesKt.to(StringExtKt.FlutterError(p0), IsEnabledMessage(p1))));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void IsEnabledMessageCompanion(List<Pair<String, Boolean>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<Pair<String, Boolean>> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessageCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Pair pair = (Pair) it.next();
            arrayList.add(TuplesKt.to(pair.getFirst(), IsEnabledMessage(((Boolean) pair.getSecond()).booleanValue())));
        }
        ColorUtilsCompanion(arrayList);
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion("erro_geral");
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        int i5 = FlutterError + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        List list = (List) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(list, bundle);
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return unitIsEnabledMessage;
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void ColorUtils(String p0, String p1) {
        int iFlutterError = f.FlutterError();
        FlutterError(f.FlutterError(), iFlutterError, f.FlutterError(), new Object[]{this, p0, p1}, f.FlutterError(), -384743436, 384743437);
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics
    public final void FlutterError() {
        int iFlutterError = f.FlutterError();
        FlutterError(f.FlutterError(), iFlutterError, f.FlutterError(), new Object[]{this}, f.FlutterError(), 519689671, -519689669);
    }

    private static String IsEnabledMessage(boolean p0) {
        String str;
        int i = 2 % 2;
        if (p0) {
            int i2 = IsEnabledMessageCompanion + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = "sim";
        } else {
            str = "nao";
        }
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    static {
        int i = IsEnabledMessage + 7;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(str, str2, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(str, str2, bundle);
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(List list, Bundle bundle) {
        Object[] objArr = {list, bundle};
        return (Unit) FlutterError(f.FlutterError(), f.FlutterError(), f.FlutterError(), objArr, f.FlutterError(), 913360304, -913360304);
    }

    public static /* synthetic */ Unit ColorUtils(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, bundle);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return unitIsEnabledMessage;
    }
}
