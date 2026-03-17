package androidx.compose.ui.graphics;

import android.graphics.PorterDuff;
import androidx.compose.ui.graphics.BlendMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/BlendMode;", "Landroid/graphics/BlendMode;", "di_", "(I)Landroid/graphics/BlendMode;", "Landroid/graphics/PorterDuff$Mode;", "ColorUtilsCompanion", "(I)Landroid/graphics/PorterDuff$Mode;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidBlendMode_androidKt {
    public static final PorterDuff.Mode ColorUtilsCompanion(int i) {
        BlendMode.Companion companion = BlendMode.INSTANCE;
        if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.IsEnabledMessage())) {
            return PorterDuff.Mode.CLEAR;
        }
        BlendMode.Companion companion2 = BlendMode.INSTANCE;
        if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallback_Parcel())) {
            return PorterDuff.Mode.SRC;
        }
        BlendMode.Companion companion3 = BlendMode.INSTANCE;
        if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ToggleMessageCompanion())) {
            return PorterDuff.Mode.DST;
        }
        BlendMode.Companion companion4 = BlendMode.INSTANCE;
        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsServiceStub())) {
            BlendMode.Companion companion5 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCompanioncodec2())) {
                return PorterDuff.Mode.DST_OVER;
            }
            BlendMode.Companion companion6 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsServiceStubProxy())) {
                return PorterDuff.Mode.SRC_IN;
            }
            BlendMode.Companion companion7 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApi())) {
                return PorterDuff.Mode.DST_IN;
            }
            BlendMode.Companion companion8 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.IEngagementSignalsCallback())) {
                return PorterDuff.Mode.SRC_OUT;
            }
            BlendMode.Companion companion9 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.Messages_gKt())) {
                return PorterDuff.Mode.DST_OUT;
            }
            BlendMode.Companion companion10 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsService())) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            BlendMode.Companion companion11 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCompanion())) {
                return PorterDuff.Mode.DST_ATOP;
            }
            BlendMode.Companion companion12 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsService_Parcel())) {
                return PorterDuff.Mode.XOR;
            }
            BlendMode.Companion companion13 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion._CREATION())) {
                return PorterDuff.Mode.ADD;
            }
            BlendMode.Companion companion14 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsServiceDefault())) {
                return PorterDuff.Mode.SCREEN;
            }
            BlendMode.Companion companion15 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallbackDefault())) {
                return PorterDuff.Mode.OVERLAY;
            }
            BlendMode.Companion companion16 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ColorUtils())) {
                return PorterDuff.Mode.DARKEN;
            }
            BlendMode.Companion companion17 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ArtificialStackFrames())) {
                return PorterDuff.Mode.LIGHTEN;
            }
            BlendMode.Companion companion18 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallback())) {
                return PorterDuff.Mode.MULTIPLY;
            }
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    public static final android.graphics.BlendMode di_(int i) {
        BlendMode.Companion companion = BlendMode.INSTANCE;
        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.IsEnabledMessage())) {
            BlendMode.Companion companion2 = BlendMode.INSTANCE;
            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallback_Parcel())) {
                BlendMode.Companion companion3 = BlendMode.INSTANCE;
                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ToggleMessageCompanion())) {
                    BlendMode.Companion companion4 = BlendMode.INSTANCE;
                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsServiceStub())) {
                        BlendMode.Companion companion5 = BlendMode.INSTANCE;
                        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCompanioncodec2())) {
                            BlendMode.Companion companion6 = BlendMode.INSTANCE;
                            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsServiceStubProxy())) {
                                BlendMode.Companion companion7 = BlendMode.INSTANCE;
                                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApi())) {
                                    BlendMode.Companion companion8 = BlendMode.INSTANCE;
                                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.IEngagementSignalsCallback())) {
                                        BlendMode.Companion companion9 = BlendMode.INSTANCE;
                                        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.Messages_gKt())) {
                                            BlendMode.Companion companion10 = BlendMode.INSTANCE;
                                            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsService())) {
                                                BlendMode.Companion companion11 = BlendMode.INSTANCE;
                                                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCompanion())) {
                                                    BlendMode.Companion companion12 = BlendMode.INSTANCE;
                                                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsService_Parcel())) {
                                                        BlendMode.Companion companion13 = BlendMode.INSTANCE;
                                                        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion._CREATION())) {
                                                            BlendMode.Companion companion14 = BlendMode.INSTANCE;
                                                            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallback())) {
                                                                BlendMode.Companion companion15 = BlendMode.INSTANCE;
                                                                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsServiceDefault())) {
                                                                    BlendMode.Companion companion16 = BlendMode.INSTANCE;
                                                                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallbackDefault())) {
                                                                        BlendMode.Companion companion17 = BlendMode.INSTANCE;
                                                                        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ColorUtils())) {
                                                                            BlendMode.Companion companion18 = BlendMode.INSTANCE;
                                                                            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ArtificialStackFrames())) {
                                                                                BlendMode.Companion companion19 = BlendMode.INSTANCE;
                                                                                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.FlutterError())) {
                                                                                    BlendMode.Companion companion20 = BlendMode.INSTANCE;
                                                                                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ColorUtilsCompanion())) {
                                                                                        BlendMode.Companion companion21 = BlendMode.INSTANCE;
                                                                                        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCodec())) {
                                                                                            BlendMode.Companion companion22 = BlendMode.INSTANCE;
                                                                                            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallbackStub())) {
                                                                                                BlendMode.Companion companion23 = BlendMode.INSTANCE;
                                                                                                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ToggleMessage())) {
                                                                                                    BlendMode.Companion companion24 = BlendMode.INSTANCE;
                                                                                                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0())) {
                                                                                                        BlendMode.Companion companion25 = BlendMode.INSTANCE;
                                                                                                        if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.CoroutineDebuggingKt())) {
                                                                                                            BlendMode.Companion companion26 = BlendMode.INSTANCE;
                                                                                                            if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1())) {
                                                                                                                BlendMode.Companion companion27 = BlendMode.INSTANCE;
                                                                                                                if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.ICustomTabsCallbackStubProxy())) {
                                                                                                                    BlendMode.Companion companion28 = BlendMode.INSTANCE;
                                                                                                                    if (!BlendMode.IsEnabledMessage(i, BlendMode.Companion.IsEnabledMessageCompanion())) {
                                                                                                                        BlendMode.Companion companion29 = BlendMode.INSTANCE;
                                                                                                                        if (BlendMode.IsEnabledMessage(i, BlendMode.Companion._BOUNDARY())) {
                                                                                                                            return android.graphics.BlendMode.LUMINOSITY;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return android.graphics.BlendMode.COLOR;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return android.graphics.BlendMode.SATURATION;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return android.graphics.BlendMode.HUE;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return android.graphics.BlendMode.MULTIPLY;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return android.graphics.BlendMode.EXCLUSION;
                                                                                                    }
                                                                                                } else {
                                                                                                    return android.graphics.BlendMode.DIFFERENCE;
                                                                                                }
                                                                                            } else {
                                                                                                return android.graphics.BlendMode.SOFT_LIGHT;
                                                                                            }
                                                                                        } else {
                                                                                            return android.graphics.BlendMode.HARD_LIGHT;
                                                                                        }
                                                                                    } else {
                                                                                        return android.graphics.BlendMode.COLOR_BURN;
                                                                                    }
                                                                                } else {
                                                                                    return android.graphics.BlendMode.COLOR_DODGE;
                                                                                }
                                                                            } else {
                                                                                return android.graphics.BlendMode.LIGHTEN;
                                                                            }
                                                                        } else {
                                                                            return android.graphics.BlendMode.DARKEN;
                                                                        }
                                                                    } else {
                                                                        return android.graphics.BlendMode.OVERLAY;
                                                                    }
                                                                } else {
                                                                    return android.graphics.BlendMode.SCREEN;
                                                                }
                                                            } else {
                                                                return android.graphics.BlendMode.MODULATE;
                                                            }
                                                        } else {
                                                            return android.graphics.BlendMode.PLUS;
                                                        }
                                                    } else {
                                                        return android.graphics.BlendMode.XOR;
                                                    }
                                                } else {
                                                    return android.graphics.BlendMode.DST_ATOP;
                                                }
                                            } else {
                                                return android.graphics.BlendMode.SRC_ATOP;
                                            }
                                        } else {
                                            return android.graphics.BlendMode.DST_OUT;
                                        }
                                    } else {
                                        return android.graphics.BlendMode.SRC_OUT;
                                    }
                                } else {
                                    return android.graphics.BlendMode.DST_IN;
                                }
                            } else {
                                return android.graphics.BlendMode.SRC_IN;
                            }
                        } else {
                            return android.graphics.BlendMode.DST_OVER;
                        }
                    }
                    return android.graphics.BlendMode.SRC_OVER;
                }
                return android.graphics.BlendMode.DST;
            }
            return android.graphics.BlendMode.SRC;
        }
        return android.graphics.BlendMode.CLEAR;
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[android.graphics.BlendMode.values().length];
            try {
                iArr[android.graphics.BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[android.graphics.BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[android.graphics.BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[android.graphics.BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[android.graphics.BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[android.graphics.BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[android.graphics.BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[android.graphics.BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[android.graphics.BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[android.graphics.BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[android.graphics.BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[android.graphics.BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[android.graphics.BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[android.graphics.BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[android.graphics.BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[android.graphics.BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[android.graphics.BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
