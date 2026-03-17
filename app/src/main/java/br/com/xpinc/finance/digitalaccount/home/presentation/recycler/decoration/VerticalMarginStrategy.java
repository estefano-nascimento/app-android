package br.com.xpinc.finance.digitalaccount.home.presentation.recycler.decoration;

import android.content.res.Resources;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.home.presentation.recycler.DigitalAccountHomeSections;
import br.com.xpinc.financecomponenents.patterns.IMarginStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0014\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u0012\u001a\u00020\u0007H\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/decoration/VerticalMarginStrategy;", "Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;", "resources", "Landroid/content/res/Resources;", "<init>", "(Landroid/content/res/Resources;)V", "resolveMarginBasedOnNextItem", "Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "itemPosition", "", "currentItemViewType", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "nextItemViewType", "resolveMargin", "resolveShortcutMargin", "resolveServiceMargin", "itemViewType", "resolveBannerMargin", "resolveBankCardMargin", "resolveAssistanceMargin", "resolveTransactionItemMargin", "resolveTitleMargin", "digitalaccount_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalMarginStrategy implements IMarginStrategy {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Resources FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~i5;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i4 | i6);
        int i12 = i5 | i11;
        int i13 = (~(i5 | i6)) | (~(i7 | i8 | i9)) | i11 | (~(i4 | i5));
        int i14 = i4 + i6 + i + (1272450877 * i2) + ((-51365948) * i3);
        int i15 = i14 * i14;
        int i16 = ((-261444822) * i4) + 922746880 + ((-1437248296) * i6) + ((-1175803474) * i10) + (i12 * 587901737) + (587901737 * i13) + ((-849346560) * i) + ((-1881145344) * i2) + ((-578813952) * i3) + ((-124846080) * i15);
        int i17 = (i4 * 1187242746) + 1002376400 + (i6 * 1187242392) + (i10 * (-354)) + (i12 * 177) + (i13 * 177) + (i * 1187242569) + (i2 * (-1484311963)) + (i3 * 1141305060) + (i15 * 516358144);
        return i16 + ((i17 * i17) * (-861863936)) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public VerticalMarginStrategy(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessageCompanion(int i, IHomeSections iHomeSections, IHomeSections iHomeSections2) {
        OutRectSpacing outRectSpacingFlutterError;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(iHomeSections, "");
        Intrinsics.checkNotNullParameter(iHomeSections2, "");
        Object obj = null;
        if (iHomeSections == DigitalAccountHomeSections.ToggleMessage) {
            int i5 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            outRectSpacingFlutterError = ColorUtilsCompanion(i, iHomeSections2);
        } else if (iHomeSections == DigitalAccountHomeSections.WakelockPlusApiCompanion) {
            int i7 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                outRectSpacingFlutterError = FlutterError(iHomeSections2);
                int i8 = 17 / 0;
            } else {
                outRectSpacingFlutterError = FlutterError(iHomeSections2);
            }
        } else if (iHomeSections == DigitalAccountHomeSections.IsEnabledMessageCompanion) {
            outRectSpacingFlutterError = FlutterError();
        } else if (iHomeSections == DigitalAccountHomeSections.WakelockPlusApi) {
            int i9 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            outRectSpacingFlutterError = (OutRectSpacing) ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, iHomeSections2}, 1545056513, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1545056512);
        } else {
            if (iHomeSections != DigitalAccountHomeSections.FlutterError) {
                StringBuilder sb = new StringBuilder("This currentItemViewType: ");
                sb.append(iHomeSections);
                sb.append(" should no be treated here");
                throw new RuntimeException(sb.toString());
            }
            int i10 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            outRectSpacingFlutterError = (OutRectSpacing) ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, iHomeSections2}, 405110670, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -405110670);
        }
        int i12 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i12 % 128;
        if (i12 % 2 != 0) {
            return outRectSpacingFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessage(int i, IHomeSections iHomeSections) {
        OutRectSpacing outRectSpacingIsEnabledMessage;
        int i2;
        int i3;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i5 % 128;
        Object obj = null;
        if (i5 % 2 == 0) {
            Intrinsics.checkNotNullParameter(iHomeSections, "");
            DigitalAccountHomeSections digitalAccountHomeSections = DigitalAccountHomeSections.Messages_gKt;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(iHomeSections, "");
        if (iHomeSections != DigitalAccountHomeSections.Messages_gKt) {
            if (iHomeSections != DigitalAccountHomeSections.ColorUtils && iHomeSections != DigitalAccountHomeSections.IsEnabledMessageCompanion) {
                if (iHomeSections == DigitalAccountHomeSections.ColorUtilsCompanion) {
                    return IsEnabledMessage();
                }
                if (iHomeSections != DigitalAccountHomeSections.FlutterError) {
                    StringBuilder sb = new StringBuilder("This currentItemViewType: ");
                    sb.append(iHomeSections);
                    sb.append(" should no be treated here");
                    throw new RuntimeException(sb.toString());
                }
                outRectSpacingIsEnabledMessage = IsEnabledMessage(this);
                i2 = ColorUtilsCompanion + 9;
                i3 = i2 % 128;
            }
            return FlutterError();
        }
        int i6 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        outRectSpacingIsEnabledMessage = ColorUtilsCompanion();
        i2 = ColorUtilsCompanion + 115;
        i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i7 = i2 % 2;
        return outRectSpacingIsEnabledMessage;
    }

    private final OutRectSpacing ColorUtilsCompanion() {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessage), this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessage), 0, 0, 12, null);
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return outRectSpacing;
    }

    private final OutRectSpacing FlutterError(IHomeSections iHomeSections) {
        OutRectSpacing outRectSpacing;
        int i;
        int i2 = 2 % 2;
        if (iHomeSections == DigitalAccountHomeSections.WakelockPlusApiCompanion) {
            outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), 0, 0, 0, 14, null);
            i = ColorUtilsCompanion + 75;
            IsEnabledMessage = i % 128;
        } else {
            outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.FlutterError), 0, 0, 0, 14, null);
            i = IsEnabledMessage + 87;
            ColorUtilsCompanion = i % 128;
        }
        int i3 = i % 2;
        return outRectSpacing;
    }

    private static /* synthetic */ OutRectSpacing IsEnabledMessage(VerticalMarginStrategy verticalMarginStrategy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OutRectSpacing outRectSpacing = (OutRectSpacing) ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{verticalMarginStrategy, null}, 405110670, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -405110670);
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return outRectSpacing;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        OutRectSpacing outRectSpacing;
        VerticalMarginStrategy verticalMarginStrategy = (VerticalMarginStrategy) objArr[0];
        IHomeSections iHomeSections = (IHomeSections) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            DigitalAccountHomeSections digitalAccountHomeSections = DigitalAccountHomeSections.FlutterError;
            throw null;
        }
        if (iHomeSections == DigitalAccountHomeSections.FlutterError) {
            outRectSpacing = new OutRectSpacing(verticalMarginStrategy.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), 0, 0, 0, 14, null);
        } else {
            outRectSpacing = new OutRectSpacing(verticalMarginStrategy.FlutterError.getDimensionPixelOffset(R.dimen.FlutterError), 0, 0, 0, 14, null);
        }
        int i3 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return outRectSpacing;
        }
        obj.hashCode();
        throw null;
    }

    private final OutRectSpacing FlutterError() {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.FlutterError), 0, 0, 0, 14, null);
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return outRectSpacing;
    }

    private final OutRectSpacing IsEnabledMessage() {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), 0, 0, 0, 14, null);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return outRectSpacing;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        VerticalMarginStrategy verticalMarginStrategy = (VerticalMarginStrategy) objArr[0];
        IHomeSections iHomeSections = (IHomeSections) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (iHomeSections == DigitalAccountHomeSections.WakelockPlusApi) {
            return new OutRectSpacing(verticalMarginStrategy.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), 0, 0, 0, 14, null);
        }
        OutRectSpacing outRectSpacing = new OutRectSpacing(verticalMarginStrategy.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessage), 0, 0, 0, 14, null);
        int i4 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return outRectSpacing;
        }
        int i5 = 5 % 3;
        return outRectSpacing;
    }

    private final OutRectSpacing ColorUtilsCompanion(int i, IHomeSections iHomeSections) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (i == 0) {
            return new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtilsCompanion), this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtilsCompanion), 0, 0, 12, null);
        }
        if (iHomeSections == DigitalAccountHomeSections.ToggleMessage) {
            return new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtils), 0, 0, 0, 14, null);
        }
        if (iHomeSections != DigitalAccountHomeSections.ColorUtilsCompanion) {
            int i4 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (iHomeSections != DigitalAccountHomeSections.WakelockPlusApiCompanion) {
                return new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessage), 0, 0, 0, 14, null);
            }
        }
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtilsCompanion), 0, 0, 0, 14, null);
        int i6 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return outRectSpacing;
    }

    private final OutRectSpacing ColorUtils(IHomeSections iHomeSections) {
        return (OutRectSpacing) ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, iHomeSections}, 1545056513, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1545056512);
    }

    private final OutRectSpacing IsEnabledMessageCompanion(IHomeSections iHomeSections) {
        return (OutRectSpacing) ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, iHomeSections}, 405110670, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -405110670);
    }
}
