package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.FontWeight;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontMatcher;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/font/Font;", "p0", "Landroidx/compose/ui/text/font/FontWeight;", "p1", "Landroidx/compose/ui/text/font/FontStyle;", "p2", "IsEnabledMessage", "(Ljava/util/List;Landroidx/compose/ui/text/font/FontWeight;I)Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FontMatcher {
    public static List<Font> IsEnabledMessage(List<? extends Font> p0, FontWeight p1, int p2) {
        ArrayList arrayList = new ArrayList(p0.size());
        int size = p0.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Font font = p0.get(i2);
            Font font2 = font;
            if (Intrinsics.areEqual(font2.getColorUtilsCompanion(), p1) && FontStyle.IsEnabledMessageCompanion(font2.getColorUtils(), p2)) {
                arrayList.add(font);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(p0.size());
        int size2 = p0.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Font font3 = p0.get(i3);
            if (FontStyle.IsEnabledMessageCompanion(font3.getColorUtils(), p2)) {
                arrayList3.add(font3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            p0 = arrayList4;
        }
        List<? extends Font> list = p0;
        FontWeight.Companion companion = FontWeight.INSTANCE;
        FontWeight fontWeight = null;
        if (Intrinsics.compare(p1.FlutterError, FontWeight.Companion.ColorUtilsCompanion().FlutterError) >= 0) {
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            if (Intrinsics.compare(p1.FlutterError, FontWeight.Companion.WakelockPlusApiCompanion().FlutterError) <= 0) {
                FontWeight.Companion companion3 = FontWeight.INSTANCE;
                FontWeight fontWeightWakelockPlusApiCompanion = FontWeight.Companion.WakelockPlusApiCompanion();
                int size3 = list.size();
                FontWeight fontWeight2 = null;
                FontWeight fontWeight3 = null;
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        break;
                    }
                    FontWeight colorUtilsCompanion = ((Font) list.get(i4)).getColorUtilsCompanion();
                    if (fontWeightWakelockPlusApiCompanion == null || Intrinsics.compare(colorUtilsCompanion.FlutterError, fontWeightWakelockPlusApiCompanion.FlutterError) <= 0) {
                        if (Intrinsics.compare(colorUtilsCompanion.FlutterError, p1.FlutterError) < 0) {
                            if (fontWeight2 == null || Intrinsics.compare(colorUtilsCompanion.FlutterError, fontWeight2.FlutterError) > 0) {
                                fontWeight2 = colorUtilsCompanion;
                            }
                        } else {
                            if (Intrinsics.compare(colorUtilsCompanion.FlutterError, p1.FlutterError) <= 0) {
                                fontWeight2 = colorUtilsCompanion;
                                fontWeight3 = fontWeight2;
                                break;
                            }
                            if (fontWeight3 == null || Intrinsics.compare(colorUtilsCompanion.FlutterError, fontWeight3.FlutterError) < 0) {
                                fontWeight3 = colorUtilsCompanion;
                            }
                        }
                    }
                    i4++;
                }
                if (fontWeight3 != null) {
                    fontWeight2 = fontWeight3;
                }
                ArrayList arrayList5 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    Object obj = list.get(i5);
                    if (Intrinsics.areEqual(((Font) obj).getColorUtilsCompanion(), fontWeight2)) {
                        arrayList5.add(obj);
                    }
                }
                ArrayList arrayList6 = arrayList5;
                if (arrayList6.isEmpty()) {
                    FontWeight.Companion companion4 = FontWeight.INSTANCE;
                    FontWeight fontWeightWakelockPlusApiCompanion2 = FontWeight.Companion.WakelockPlusApiCompanion();
                    int size5 = list.size();
                    FontWeight fontWeight4 = null;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size5) {
                            break;
                        }
                        FontWeight colorUtilsCompanion2 = ((Font) list.get(i6)).getColorUtilsCompanion();
                        if (fontWeightWakelockPlusApiCompanion2 == null || Intrinsics.compare(colorUtilsCompanion2.FlutterError, fontWeightWakelockPlusApiCompanion2.FlutterError) >= 0) {
                            if (Intrinsics.compare(colorUtilsCompanion2.FlutterError, p1.FlutterError) < 0) {
                                if (fontWeight == null || Intrinsics.compare(colorUtilsCompanion2.FlutterError, fontWeight.FlutterError) > 0) {
                                    fontWeight = colorUtilsCompanion2;
                                }
                            } else {
                                if (Intrinsics.compare(colorUtilsCompanion2.FlutterError, p1.FlutterError) <= 0) {
                                    fontWeight = colorUtilsCompanion2;
                                    fontWeight4 = fontWeight;
                                    break;
                                }
                                if (fontWeight4 == null || Intrinsics.compare(colorUtilsCompanion2.FlutterError, fontWeight4.FlutterError) < 0) {
                                    fontWeight4 = colorUtilsCompanion2;
                                }
                            }
                        }
                        i6++;
                    }
                    if (fontWeight4 != null) {
                        fontWeight = fontWeight4;
                    }
                    ArrayList arrayList7 = new ArrayList(list.size());
                    int size6 = list.size();
                    while (i < size6) {
                        Object obj2 = list.get(i);
                        if (Intrinsics.areEqual(((Font) obj2).getColorUtilsCompanion(), fontWeight)) {
                            arrayList7.add(obj2);
                        }
                        i++;
                    }
                    arrayList6 = arrayList7;
                }
                return arrayList6;
            }
            int size7 = list.size();
            FontWeight fontWeight5 = null;
            int i7 = 0;
            while (true) {
                if (i7 >= size7) {
                    break;
                }
                FontWeight colorUtilsCompanion3 = ((Font) list.get(i7)).getColorUtilsCompanion();
                if (Intrinsics.compare(colorUtilsCompanion3.FlutterError, p1.FlutterError) < 0) {
                    if (fontWeight == null || Intrinsics.compare(colorUtilsCompanion3.FlutterError, fontWeight.FlutterError) > 0) {
                        fontWeight = colorUtilsCompanion3;
                    }
                } else {
                    if (Intrinsics.compare(colorUtilsCompanion3.FlutterError, p1.FlutterError) <= 0) {
                        fontWeight = colorUtilsCompanion3;
                        fontWeight5 = fontWeight;
                        break;
                    }
                    if (fontWeight5 == null || Intrinsics.compare(colorUtilsCompanion3.FlutterError, fontWeight5.FlutterError) < 0) {
                        fontWeight5 = colorUtilsCompanion3;
                    }
                }
                i7++;
            }
            if (fontWeight5 != null) {
                fontWeight = fontWeight5;
            }
            ArrayList arrayList8 = new ArrayList(list.size());
            int size8 = list.size();
            while (i < size8) {
                Object obj3 = list.get(i);
                if (Intrinsics.areEqual(((Font) obj3).getColorUtilsCompanion(), fontWeight)) {
                    arrayList8.add(obj3);
                }
                i++;
            }
            return arrayList8;
        }
        int size9 = list.size();
        FontWeight fontWeight6 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= size9) {
                break;
            }
            FontWeight colorUtilsCompanion4 = ((Font) list.get(i8)).getColorUtilsCompanion();
            if (Intrinsics.compare(colorUtilsCompanion4.FlutterError, p1.FlutterError) < 0) {
                if (fontWeight == null || Intrinsics.compare(colorUtilsCompanion4.FlutterError, fontWeight.FlutterError) > 0) {
                    fontWeight = colorUtilsCompanion4;
                }
            } else {
                if (Intrinsics.compare(colorUtilsCompanion4.FlutterError, p1.FlutterError) <= 0) {
                    fontWeight = colorUtilsCompanion4;
                    fontWeight6 = fontWeight;
                    break;
                }
                if (fontWeight6 == null || Intrinsics.compare(colorUtilsCompanion4.FlutterError, fontWeight6.FlutterError) < 0) {
                    fontWeight6 = colorUtilsCompanion4;
                }
            }
            i8++;
        }
        if (fontWeight == null) {
            fontWeight = fontWeight6;
        }
        ArrayList arrayList9 = new ArrayList(list.size());
        int size10 = list.size();
        while (i < size10) {
            Object obj4 = list.get(i);
            if (Intrinsics.areEqual(((Font) obj4).getColorUtilsCompanion(), fontWeight)) {
                arrayList9.add(obj4);
            }
            i++;
        }
        return arrayList9;
    }
}
