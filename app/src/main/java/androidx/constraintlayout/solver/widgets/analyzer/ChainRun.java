package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ChainRun extends WidgetRun {
    ArrayList<WidgetRun> ColorUtilsCompanion;
    private int IsEnabledMessageCompanion;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        WidgetRun widgetRun;
        int i2;
        WidgetRun widgetRun2;
        super(constraintWidget);
        this.ColorUtilsCompanion = new ArrayList<>();
        this.ToggleMessage = i;
        ConstraintWidget constraintWidget3 = this.WakelockPlusApiCodec;
        ConstraintWidget constraintWidgetIsEnabledMessage = constraintWidget3.IsEnabledMessage(this.ToggleMessage);
        while (true) {
            ConstraintWidget constraintWidget4 = constraintWidgetIsEnabledMessage;
            constraintWidget2 = constraintWidget3;
            constraintWidget3 = constraintWidget4;
            if (constraintWidget3 == null) {
                break;
            } else {
                constraintWidgetIsEnabledMessage = constraintWidget3.IsEnabledMessage(this.ToggleMessage);
            }
        }
        this.WakelockPlusApiCodec = constraintWidget2;
        ArrayList<WidgetRun> arrayList = this.ColorUtilsCompanion;
        int i3 = this.ToggleMessage;
        if (i3 == 0) {
            widgetRun = constraintWidget2.ToggleMessageCompanion;
        } else {
            widgetRun = i3 == 1 ? constraintWidget2.MediaBrowserCompatMediaBrowserImplBase4 : null;
        }
        arrayList.add(widgetRun);
        ConstraintWidget constraintWidgetIsEnabledMessageCompanion = constraintWidget2.IsEnabledMessageCompanion(this.ToggleMessage);
        while (constraintWidgetIsEnabledMessageCompanion != null) {
            ArrayList<WidgetRun> arrayList2 = this.ColorUtilsCompanion;
            int i4 = this.ToggleMessage;
            if (i4 == 0) {
                widgetRun2 = constraintWidgetIsEnabledMessageCompanion.ToggleMessageCompanion;
            } else {
                widgetRun2 = i4 == 1 ? constraintWidgetIsEnabledMessageCompanion.MediaBrowserCompatMediaBrowserImplBase4 : null;
            }
            arrayList2.add(widgetRun2);
            constraintWidgetIsEnabledMessageCompanion = constraintWidgetIsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ToggleMessage);
        }
        for (WidgetRun widgetRun3 : this.ColorUtilsCompanion) {
            if (this.ToggleMessage == 0) {
                widgetRun3.WakelockPlusApiCodec.Messages_gKt = this;
            } else if (this.ToggleMessage == 1) {
                widgetRun3.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase5 = this;
            }
        }
        if (this.ToggleMessage == 0 && ((ConstraintWidgetContainer) this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler).MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 && this.ColorUtilsCompanion.size() > 1) {
            ArrayList<WidgetRun> arrayList3 = this.ColorUtilsCompanion;
            this.WakelockPlusApiCodec = arrayList3.get(arrayList3.size() - 1).WakelockPlusApiCodec;
        }
        if (this.ToggleMessage == 0) {
            i2 = this.WakelockPlusApiCodec.IEngagementSignalsCallback_Parcel;
        } else {
            i2 = this.WakelockPlusApiCodec.MediaBrowserCompatItemCallbackItemCallbackApi23;
        }
        this.IsEnabledMessageCompanion = i2;
    }

    public String toString() {
        String strConcat = "ChainRun ".concat(this.ToggleMessage == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder();
            sb.append(strConcat);
            sb.append("<");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(widgetRun);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string2);
            sb3.append("> ");
            strConcat = sb3.toString();
        }
        return strConcat;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean ColorUtilsCompanion() {
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            if (!this.ColorUtilsCompanion.get(i).ColorUtilsCompanion()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final long IsEnabledMessageCompanion() {
        int size = this.ColorUtilsCompanion.size();
        long jIsEnabledMessageCompanion = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun widgetRun = this.ColorUtilsCompanion.get(i);
            jIsEnabledMessageCompanion = jIsEnabledMessageCompanion + ((long) widgetRun.WakelockPlusApiCompanioncodec2.IsEnabledMessage) + widgetRun.IsEnabledMessageCompanion() + ((long) widgetRun.IsEnabledMessage.IsEnabledMessage);
        }
        return jIsEnabledMessageCompanion;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    final void FlutterError() {
        this.ToggleMessageCompanion = null;
        Iterator<WidgetRun> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            it.next().FlutterError();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    public final void ToggleMessage() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        float f2;
        int i9;
        int i10;
        float f3;
        int i11;
        if (this.WakelockPlusApiCompanioncodec2.Messages_gKt && this.IsEnabledMessage.Messages_gKt) {
            ConstraintWidget constraintWidget = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler;
            boolean z = (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? false : ((ConstraintWidgetContainer) constraintWidget).MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
            int i12 = this.IsEnabledMessage.ArtificialStackFrames - this.WakelockPlusApiCompanioncodec2.ArtificialStackFrames;
            int size = this.ColorUtilsCompanion.size();
            int i13 = 0;
            while (true) {
                i = -1;
                i2 = 8;
                if (i13 >= size) {
                    i13 = -1;
                    break;
                } else if (this.ColorUtilsCompanion.get(i13).WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                    break;
                } else {
                    i13++;
                }
            }
            int i14 = size - 1;
            int i15 = i14;
            while (true) {
                if (i15 < 0) {
                    break;
                }
                if (this.ColorUtilsCompanion.get(i15).WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                    i = i15;
                    break;
                }
                i15--;
            }
            int i16 = 0;
            while (i16 < 2) {
                int i17 = 0;
                i4 = 0;
                i5 = 0;
                int i18 = 0;
                f = 0.0f;
                while (i17 < size) {
                    WidgetRun widgetRun = this.ColorUtilsCompanion.get(i17);
                    if (widgetRun.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 != i2) {
                        i18++;
                        if (i17 > 0 && i17 >= i13) {
                            i4 += widgetRun.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                        }
                        int i19 = widgetRun.FlutterError.ArtificialStackFrames;
                        boolean z2 = widgetRun.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z2) {
                            if (this.ToggleMessage == 0 && !widgetRun.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.Messages_gKt) {
                                return;
                            }
                            if (this.ToggleMessage == 1 && !widgetRun.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.Messages_gKt) {
                                return;
                            }
                        } else {
                            if (widgetRun.WakelockPlusApiCompanion == 1 && i16 == 0) {
                                i19 = widgetRun.FlutterError.WakelockPlusApiCompanioncodec2;
                                i5++;
                            } else if (widgetRun.FlutterError.Messages_gKt) {
                            }
                            z2 = true;
                        }
                        if (z2) {
                            i4 += i19;
                        } else {
                            i5++;
                            float f4 = widgetRun.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi213[this.ToggleMessage];
                            if (f4 >= 0.0f) {
                                f += f4;
                            }
                        }
                        if (i17 < i14 && i17 < i) {
                            i4 += -widgetRun.IsEnabledMessage.IsEnabledMessage;
                        }
                    }
                    i17++;
                    i2 = 8;
                }
                if (i4 < i12 || i5 == 0) {
                    i3 = i18;
                    break;
                } else {
                    i16++;
                    i2 = 8;
                }
            }
            i3 = 0;
            i4 = 0;
            i5 = 0;
            f = 0.0f;
            int i20 = this.WakelockPlusApiCompanioncodec2.ArtificialStackFrames;
            if (z) {
                i20 = this.IsEnabledMessage.ArtificialStackFrames;
            }
            if (i4 > i12) {
                int i21 = (int) (((i4 - i12) / 2.0f) + 0.5f);
                i20 = z ? i20 + i21 : i20 - i21;
            }
            if (i5 > 0) {
                float f5 = i12 - i4;
                int i22 = (int) ((f5 / i5) + 0.5f);
                int i23 = 0;
                int i24 = 0;
                while (i23 < size) {
                    WidgetRun widgetRun2 = this.ColorUtilsCompanion.get(i23);
                    int i25 = i22;
                    if (widgetRun2.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 == 8 || widgetRun2.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || widgetRun2.FlutterError.Messages_gKt) {
                        i10 = i20;
                        f3 = f5;
                        i11 = i4;
                    } else {
                        int i26 = f > 0.0f ? (int) (((widgetRun2.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi213[this.ToggleMessage] * f5) / f) + 0.5f) : i25;
                        if (this.ToggleMessage == 0) {
                            int i27 = widgetRun2.WakelockPlusApiCodec.ITrustedWebActivityService_Parcel;
                            f3 = f5;
                            i11 = i4;
                            i10 = i20;
                            int iMax = Math.max(widgetRun2.WakelockPlusApiCodec.INotificationSideChannelStubProxy, widgetRun2.WakelockPlusApiCompanion == 1 ? Math.min(i26, widgetRun2.FlutterError.WakelockPlusApiCompanioncodec2) : i26);
                            if (i27 > 0) {
                                iMax = Math.min(i27, iMax);
                            }
                            if (iMax != i26) {
                                i24++;
                                i26 = iMax;
                            }
                        } else {
                            i10 = i20;
                            f3 = f5;
                            i11 = i4;
                            int i28 = widgetRun2.WakelockPlusApiCodec.INotificationSideChannelDefault;
                            int iMax2 = Math.max(widgetRun2.WakelockPlusApiCodec.read, widgetRun2.WakelockPlusApiCompanion == 1 ? Math.min(i26, widgetRun2.FlutterError.WakelockPlusApiCompanioncodec2) : i26);
                            if (i28 > 0) {
                                iMax2 = Math.min(i28, iMax2);
                            }
                            if (iMax2 != i26) {
                                i24++;
                                i26 = iMax2;
                            }
                        }
                        widgetRun2.FlutterError.ColorUtils(i26);
                    }
                    i23++;
                    i22 = i25;
                    f5 = f3;
                    i4 = i11;
                    i20 = i10;
                }
                i6 = i20;
                int i29 = i4;
                if (i24 > 0) {
                    i5 -= i24;
                    int i30 = 0;
                    for (int i31 = 0; i31 < size; i31++) {
                        WidgetRun widgetRun3 = this.ColorUtilsCompanion.get(i31);
                        if (widgetRun3.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                            if (i31 > 0 && i31 >= i13) {
                                i30 += widgetRun3.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            }
                            i30 += widgetRun3.FlutterError.ArtificialStackFrames;
                            if (i31 < i14 && i31 < i) {
                                i30 += -widgetRun3.IsEnabledMessage.IsEnabledMessage;
                            }
                        }
                    }
                    i4 = i30;
                } else {
                    i4 = i29;
                }
                i8 = 2;
                if (this.IsEnabledMessageCompanion == 2 && i24 == 0) {
                    i7 = 0;
                    this.IsEnabledMessageCompanion = 0;
                } else {
                    i7 = 0;
                }
            } else {
                i6 = i20;
                i7 = 0;
                i8 = 2;
            }
            if (i4 > i12) {
                this.IsEnabledMessageCompanion = i8;
            }
            if (i3 > 0 && i5 == 0 && i13 == i) {
                this.IsEnabledMessageCompanion = i8;
            }
            int i32 = this.IsEnabledMessageCompanion;
            if (i32 == 1) {
                if (i3 > 1) {
                    i9 = (i12 - i4) / (i3 - 1);
                } else {
                    i9 = i3 == 1 ? (i12 - i4) / 2 : i7;
                }
                if (i5 > 0) {
                    i9 = i7;
                }
                int i33 = i6;
                for (int i34 = i7; i34 < size; i34++) {
                    WidgetRun widgetRun4 = this.ColorUtilsCompanion.get(z ? size - (i34 + 1) : i34);
                    if (widgetRun4.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                        widgetRun4.WakelockPlusApiCompanioncodec2.ColorUtils(i33);
                        widgetRun4.IsEnabledMessage.ColorUtils(i33);
                    } else {
                        if (i34 > 0) {
                            i33 = z ? i33 - i9 : i33 + i9;
                        }
                        if (i34 > 0 && i34 >= i13) {
                            if (z) {
                                i33 -= widgetRun4.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            } else {
                                i33 += widgetRun4.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            }
                        }
                        if (z) {
                            widgetRun4.IsEnabledMessage.ColorUtils(i33);
                        } else {
                            widgetRun4.WakelockPlusApiCompanioncodec2.ColorUtils(i33);
                        }
                        int i35 = widgetRun4.FlutterError.ArtificialStackFrames;
                        if (widgetRun4.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.WakelockPlusApiCompanion == 1) {
                            i35 = widgetRun4.FlutterError.WakelockPlusApiCompanioncodec2;
                        }
                        i33 = z ? i33 - i35 : i33 + i35;
                        if (z) {
                            widgetRun4.WakelockPlusApiCompanioncodec2.ColorUtils(i33);
                        } else {
                            widgetRun4.IsEnabledMessage.ColorUtils(i33);
                        }
                        widgetRun4.WakelockPlusApi = true;
                        if (i34 < i14 && i34 < i) {
                            if (z) {
                                i33 -= -widgetRun4.IsEnabledMessage.IsEnabledMessage;
                            } else {
                                i33 += -widgetRun4.IsEnabledMessage.IsEnabledMessage;
                            }
                        }
                    }
                }
                return;
            }
            if (i32 == 0) {
                int i36 = (i12 - i4) / (i3 + 1);
                if (i5 > 0) {
                    i36 = i7;
                }
                int i37 = i6;
                for (int i38 = i7; i38 < size; i38++) {
                    WidgetRun widgetRun5 = this.ColorUtilsCompanion.get(z ? size - (i38 + 1) : i38);
                    if (widgetRun5.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                        widgetRun5.WakelockPlusApiCompanioncodec2.ColorUtils(i37);
                        widgetRun5.IsEnabledMessage.ColorUtils(i37);
                    } else {
                        int i39 = z ? i37 - i36 : i37 + i36;
                        if (i38 > 0 && i38 >= i13) {
                            if (z) {
                                i39 -= widgetRun5.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            } else {
                                i39 += widgetRun5.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            }
                        }
                        if (z) {
                            widgetRun5.IsEnabledMessage.ColorUtils(i39);
                        } else {
                            widgetRun5.WakelockPlusApiCompanioncodec2.ColorUtils(i39);
                        }
                        int iMin = widgetRun5.FlutterError.ArtificialStackFrames;
                        if (widgetRun5.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.WakelockPlusApiCompanion == 1) {
                            iMin = Math.min(iMin, widgetRun5.FlutterError.WakelockPlusApiCompanioncodec2);
                        }
                        i37 = z ? i39 - iMin : i39 + iMin;
                        if (z) {
                            widgetRun5.WakelockPlusApiCompanioncodec2.ColorUtils(i37);
                        } else {
                            widgetRun5.IsEnabledMessage.ColorUtils(i37);
                        }
                        if (i38 < i14 && i38 < i) {
                            if (z) {
                                i37 -= -widgetRun5.IsEnabledMessage.IsEnabledMessage;
                            } else {
                                i37 += -widgetRun5.IsEnabledMessage.IsEnabledMessage;
                            }
                        }
                    }
                }
                return;
            }
            if (i32 == 2) {
                if (this.ToggleMessage == 0) {
                    f2 = this.WakelockPlusApiCodec.IPostMessageServiceDefault;
                } else {
                    f2 = this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi21;
                }
                if (z) {
                    f2 = 1.0f - f2;
                }
                int i40 = (int) (((i12 - i4) * f2) + 0.5f);
                if (i40 < 0 || i5 > 0) {
                    i40 = i7;
                }
                int i41 = z ? i6 - i40 : i6 + i40;
                for (int i42 = i7; i42 < size; i42++) {
                    WidgetRun widgetRun6 = this.ColorUtilsCompanion.get(z ? size - (i42 + 1) : i42);
                    if (widgetRun6.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                        widgetRun6.WakelockPlusApiCompanioncodec2.ColorUtils(i41);
                        widgetRun6.IsEnabledMessage.ColorUtils(i41);
                    } else {
                        if (i42 > 0 && i42 >= i13) {
                            if (z) {
                                i41 -= widgetRun6.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            } else {
                                i41 += widgetRun6.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                            }
                        }
                        if (z) {
                            widgetRun6.IsEnabledMessage.ColorUtils(i41);
                        } else {
                            widgetRun6.WakelockPlusApiCompanioncodec2.ColorUtils(i41);
                        }
                        int i43 = widgetRun6.FlutterError.ArtificialStackFrames;
                        if (widgetRun6.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.WakelockPlusApiCompanion == 1) {
                            i43 = widgetRun6.FlutterError.WakelockPlusApiCompanioncodec2;
                        }
                        i41 = z ? i41 - i43 : i41 + i43;
                        if (z) {
                            widgetRun6.WakelockPlusApiCompanioncodec2.ColorUtils(i41);
                        } else {
                            widgetRun6.IsEnabledMessage.ColorUtils(i41);
                        }
                        if (i42 < i14 && i42 < i) {
                            if (z) {
                                i41 -= -widgetRun6.IsEnabledMessage.IsEnabledMessage;
                            } else {
                                i41 += -widgetRun6.IsEnabledMessage.IsEnabledMessage;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void IsEnabledMessage() {
        for (int i = 0; i < this.ColorUtilsCompanion.size(); i++) {
            this.ColorUtilsCompanion.get(i).IsEnabledMessage();
        }
    }

    private ConstraintWidget WakelockPlusApiCompanion() {
        for (int i = 0; i < this.ColorUtilsCompanion.size(); i++) {
            WidgetRun widgetRun = this.ColorUtilsCompanion.get(i);
            if (widgetRun.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                return widgetRun.WakelockPlusApiCodec;
            }
        }
        return null;
    }

    private ConstraintWidget Messages_gKt() {
        for (int size = this.ColorUtilsCompanion.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.ColorUtilsCompanion.get(size);
            if (widgetRun.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                return widgetRun.WakelockPlusApiCodec;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    final void ColorUtils() {
        Iterator<WidgetRun> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            it.next().ColorUtils();
        }
        int size = this.ColorUtilsCompanion.size();
        if (size <= 0) {
            return;
        }
        ConstraintWidget constraintWidget = this.ColorUtilsCompanion.get(0).WakelockPlusApiCodec;
        ConstraintWidget constraintWidget2 = this.ColorUtilsCompanion.get(size - 1).WakelockPlusApiCodec;
        if (this.ToggleMessage == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.ITrustedWebActivityCallbackStubProxy;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
            DependencyNode dependencyNodeColorUtils = ColorUtils(constraintAnchor, 0);
            int iColorUtils = constraintAnchor.ColorUtils();
            ConstraintWidget constraintWidgetWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            if (constraintWidgetWakelockPlusApiCompanion != null) {
                iColorUtils = constraintWidgetWakelockPlusApiCompanion.ITrustedWebActivityCallbackStubProxy.ColorUtils();
            }
            if (dependencyNodeColorUtils != null) {
                DependencyNode dependencyNode = this.WakelockPlusApiCompanioncodec2;
                dependencyNode.WakelockPlusApi.add(dependencyNodeColorUtils);
                dependencyNode.IsEnabledMessage = iColorUtils;
                dependencyNodeColorUtils.IsEnabledMessageCompanion.add(dependencyNode);
            }
            DependencyNode dependencyNodeColorUtils2 = ColorUtils(constraintAnchor2, 0);
            int iColorUtils2 = constraintAnchor2.ColorUtils();
            ConstraintWidget constraintWidgetMessages_gKt = Messages_gKt();
            if (constraintWidgetMessages_gKt != null) {
                iColorUtils2 = constraintWidgetMessages_gKt.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
            }
            if (dependencyNodeColorUtils2 != null) {
                DependencyNode dependencyNode2 = this.IsEnabledMessage;
                dependencyNode2.WakelockPlusApi.add(dependencyNodeColorUtils2);
                dependencyNode2.IsEnabledMessage = -iColorUtils2;
                dependencyNodeColorUtils2.IsEnabledMessageCompanion.add(dependencyNode2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.MediaBrowserCompatMediaBrowserImpl;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.ArtificialStackFrames;
            DependencyNode dependencyNodeColorUtils3 = ColorUtils(constraintAnchor3, 1);
            int iColorUtils3 = constraintAnchor3.ColorUtils();
            ConstraintWidget constraintWidgetWakelockPlusApiCompanion2 = WakelockPlusApiCompanion();
            if (constraintWidgetWakelockPlusApiCompanion2 != null) {
                iColorUtils3 = constraintWidgetWakelockPlusApiCompanion2.MediaBrowserCompatMediaBrowserImpl.ColorUtils();
            }
            if (dependencyNodeColorUtils3 != null) {
                DependencyNode dependencyNode3 = this.WakelockPlusApiCompanioncodec2;
                dependencyNode3.WakelockPlusApi.add(dependencyNodeColorUtils3);
                dependencyNode3.IsEnabledMessage = iColorUtils3;
                dependencyNodeColorUtils3.IsEnabledMessageCompanion.add(dependencyNode3);
            }
            DependencyNode dependencyNodeColorUtils4 = ColorUtils(constraintAnchor4, 1);
            int iColorUtils4 = constraintAnchor4.ColorUtils();
            ConstraintWidget constraintWidgetMessages_gKt2 = Messages_gKt();
            if (constraintWidgetMessages_gKt2 != null) {
                iColorUtils4 = constraintWidgetMessages_gKt2.ArtificialStackFrames.ColorUtils();
            }
            if (dependencyNodeColorUtils4 != null) {
                DependencyNode dependencyNode4 = this.IsEnabledMessage;
                dependencyNode4.WakelockPlusApi.add(dependencyNodeColorUtils4);
                dependencyNode4.IsEnabledMessage = -iColorUtils4;
                dependencyNodeColorUtils4.IsEnabledMessageCompanion.add(dependencyNode4);
            }
        }
        this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCodec = this;
        this.IsEnabledMessage.WakelockPlusApiCodec = this;
    }
}
