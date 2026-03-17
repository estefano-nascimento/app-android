package androidx.compose.ui.platform;

import android.text.Annotation;
import android.text.Spanned;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/AnnotatedString;", "ColorUtils", "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/AnnotatedString;", "FlutterError", "(Landroidx/compose/ui/text/AnnotatedString;)Ljava/lang/CharSequence;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidClipboardManager_androidKt {
    public static final AnnotatedString ColorUtils(CharSequence charSequence) {
        boolean z;
        TextDecoration textDecorationColorUtils;
        int iColorUtilsCompanion;
        int iColorUtilsCompanion2;
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new AnnotatedString(charSequence.toString(), null, null, 6, null);
        }
        Spanned spanned = (Spanned) charSequence;
        boolean z2 = false;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int lastIndex = ArraysKt.getLastIndex(annotationArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                Annotation annotation = annotationArr[i];
                if (Intrinsics.areEqual(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    DecodeHelper decodeHelper = new DecodeHelper(annotation.getValue());
                    MutableSpanStyle mutableSpanStyle = new MutableSpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
                    while (decodeHelper.ColorUtilsCompanion.dataAvail() > 1) {
                        byte b = decodeHelper.ColorUtilsCompanion.readByte();
                        if (b != 1) {
                            if (b == 2) {
                                if (decodeHelper.ColorUtilsCompanion.dataAvail() < 5) {
                                    break;
                                }
                                mutableSpanStyle.ToggleMessageCompanion = decodeHelper.ColorUtilsCompanion();
                                z = z2;
                            } else if (b == 3) {
                                if (decodeHelper.ColorUtilsCompanion.dataAvail() < 4) {
                                    z = false;
                                    break;
                                }
                                mutableSpanStyle.Messages_gKt = new FontWeight(decodeHelper.ColorUtilsCompanion.readInt());
                                z = false;
                            } else if (b == 4) {
                                if (decodeHelper.ColorUtilsCompanion.dataAvail() <= 0) {
                                    z = false;
                                    break;
                                }
                                byte b2 = decodeHelper.ColorUtilsCompanion.readByte();
                                if (b2 != 0 && b2 == 1) {
                                    FontStyle.Companion companion = FontStyle.INSTANCE;
                                    iColorUtilsCompanion2 = FontStyle.Companion.FlutterError();
                                } else {
                                    FontStyle.Companion companion2 = FontStyle.INSTANCE;
                                    iColorUtilsCompanion2 = FontStyle.Companion.ColorUtilsCompanion();
                                }
                                mutableSpanStyle.ToggleMessage = FontStyle.ColorUtils(iColorUtilsCompanion2);
                                z = false;
                            } else if (b != 5) {
                                if (b != 6) {
                                    if (b != 7) {
                                        if (b != 8) {
                                            if (b != 9) {
                                                if (b != 10) {
                                                    if (b != 11) {
                                                        z = false;
                                                        if (b == 12) {
                                                            if (decodeHelper.ColorUtilsCompanion.dataAvail() < 20) {
                                                                break;
                                                            }
                                                            mutableSpanStyle.WakelockPlusApiCodec = new Shadow(Color.ToggleMessageCompanion(ULong.m2050constructorimpl(decodeHelper.ColorUtilsCompanion.readLong())), OffsetKt.ColorUtils(decodeHelper.ColorUtilsCompanion.readFloat(), decodeHelper.ColorUtilsCompanion.readFloat()), decodeHelper.ColorUtilsCompanion.readFloat(), null);
                                                        }
                                                    } else if (decodeHelper.ColorUtilsCompanion.dataAvail() >= 4) {
                                                        int i2 = decodeHelper.ColorUtilsCompanion.readInt();
                                                        TextDecoration.Companion companion3 = TextDecoration.INSTANCE;
                                                        boolean z3 = (TextDecoration.Companion.IsEnabledMessageCompanion().getIsEnabledMessageCompanion() & i2) != 0;
                                                        TextDecoration.Companion companion4 = TextDecoration.INSTANCE;
                                                        boolean z4 = (i2 & TextDecoration.Companion.FlutterError().getIsEnabledMessageCompanion()) != 0;
                                                        if (z3 && z4) {
                                                            TextDecoration.Companion companion5 = TextDecoration.INSTANCE;
                                                            TextDecoration.Companion companion6 = TextDecoration.INSTANCE;
                                                            TextDecoration textDecorationIsEnabledMessageCompanion = TextDecoration.Companion.IsEnabledMessageCompanion();
                                                            TextDecoration.Companion companion7 = TextDecoration.INSTANCE;
                                                            z = false;
                                                            textDecorationColorUtils = TextDecoration.Companion.IsEnabledMessageCompanion(CollectionsKt.listOf((Object[]) new TextDecoration[]{textDecorationIsEnabledMessageCompanion, TextDecoration.Companion.FlutterError()}));
                                                        } else {
                                                            z = false;
                                                            if (z3) {
                                                                TextDecoration.Companion companion8 = TextDecoration.INSTANCE;
                                                                textDecorationColorUtils = TextDecoration.Companion.IsEnabledMessageCompanion();
                                                            } else if (z4) {
                                                                TextDecoration.Companion companion9 = TextDecoration.INSTANCE;
                                                                textDecorationColorUtils = TextDecoration.Companion.FlutterError();
                                                            } else {
                                                                TextDecoration.Companion companion10 = TextDecoration.INSTANCE;
                                                                textDecorationColorUtils = TextDecoration.Companion.ColorUtils();
                                                            }
                                                        }
                                                        mutableSpanStyle.WakelockPlusApiCompanionExternalSyntheticLambda1 = textDecorationColorUtils;
                                                    }
                                                } else if (decodeHelper.ColorUtilsCompanion.dataAvail() >= 8) {
                                                    mutableSpanStyle.ColorUtils = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(decodeHelper.ColorUtilsCompanion.readLong()));
                                                }
                                                z = false;
                                                break;
                                            }
                                            if (decodeHelper.ColorUtilsCompanion.dataAvail() < 8) {
                                                z = false;
                                                break;
                                            }
                                            mutableSpanStyle.WakelockPlusApiCompanionExternalSyntheticLambda0 = new TextGeometricTransform(decodeHelper.ColorUtilsCompanion.readFloat(), decodeHelper.ColorUtilsCompanion.readFloat());
                                        } else {
                                            if (decodeHelper.ColorUtilsCompanion.dataAvail() < 4) {
                                                z = false;
                                                break;
                                            }
                                            mutableSpanStyle.ColorUtilsCompanion = BaselineShift.IsEnabledMessageCompanion(BaselineShift.FlutterError(decodeHelper.ColorUtilsCompanion.readFloat()));
                                        }
                                    } else {
                                        if (decodeHelper.ColorUtilsCompanion.dataAvail() < 5) {
                                            z = false;
                                            break;
                                        }
                                        mutableSpanStyle.WakelockPlusApiCompanion = decodeHelper.ColorUtilsCompanion();
                                    }
                                } else {
                                    mutableSpanStyle.FlutterError = decodeHelper.ColorUtilsCompanion.readString();
                                }
                                z = false;
                            } else {
                                if (decodeHelper.ColorUtilsCompanion.dataAvail() <= 0) {
                                    z = false;
                                    break;
                                }
                                byte b3 = decodeHelper.ColorUtilsCompanion.readByte();
                                if (b3 == 0) {
                                    FontSynthesis.Companion companion11 = FontSynthesis.INSTANCE;
                                    iColorUtilsCompanion = FontSynthesis.Companion.ColorUtilsCompanion();
                                } else if (b3 == 1) {
                                    FontSynthesis.Companion companion12 = FontSynthesis.INSTANCE;
                                    iColorUtilsCompanion = FontSynthesis.Companion.FlutterError();
                                } else if (b3 == 3) {
                                    FontSynthesis.Companion companion13 = FontSynthesis.INSTANCE;
                                    iColorUtilsCompanion = FontSynthesis.Companion.ColorUtils();
                                } else if (b3 == 2) {
                                    FontSynthesis.Companion companion14 = FontSynthesis.INSTANCE;
                                    iColorUtilsCompanion = FontSynthesis.Companion.IsEnabledMessageCompanion();
                                } else {
                                    FontSynthesis.Companion companion15 = FontSynthesis.INSTANCE;
                                    iColorUtilsCompanion = FontSynthesis.Companion.ColorUtilsCompanion();
                                }
                                mutableSpanStyle.WakelockPlusApi = FontSynthesis.ColorUtils(iColorUtilsCompanion);
                                z = false;
                            }
                            z2 = z;
                        } else {
                            if (decodeHelper.ColorUtilsCompanion.dataAvail() < 8) {
                                break;
                            }
                            mutableSpanStyle.IsEnabledMessageCompanion = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(decodeHelper.ColorUtilsCompanion.readLong()));
                        }
                    }
                    z = z2;
                    arrayList.add(new AnnotatedString.Range(new SpanStyle(mutableSpanStyle.IsEnabledMessageCompanion, mutableSpanStyle.ToggleMessageCompanion, mutableSpanStyle.Messages_gKt, mutableSpanStyle.ToggleMessage, mutableSpanStyle.WakelockPlusApi, mutableSpanStyle.IsEnabledMessage, mutableSpanStyle.FlutterError, mutableSpanStyle.WakelockPlusApiCompanion, mutableSpanStyle.ColorUtilsCompanion, mutableSpanStyle.WakelockPlusApiCompanionExternalSyntheticLambda0, mutableSpanStyle.WakelockPlusApiCompanioncodec2, mutableSpanStyle.ColorUtils, mutableSpanStyle.WakelockPlusApiCompanionExternalSyntheticLambda1, mutableSpanStyle.WakelockPlusApiCodec, null, null, 49152, null), spanStart, spanEnd));
                } else {
                    z = z2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
                z2 = z;
            }
        }
        return new AnnotatedString(charSequence.toString(), arrayList, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.CharSequence FlutterError(androidx.compose.ui.text.AnnotatedString r14) {
        /*
            Method dump skipped, instruction units count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidClipboardManager_androidKt.FlutterError(androidx.compose.ui.text.AnnotatedString):java.lang.CharSequence");
    }
}
