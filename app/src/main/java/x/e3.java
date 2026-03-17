package x;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e3 implements g2 {
    public final Context ColorUtilsCompanion;

    public static final LinkedHashMap IsEnabledMessage(ScanResult scanResult) {
        String strValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = scanResult.BSSID;
        Intrinsics.checkNotNullExpressionValue(str, "");
        linkedHashMap.put("bssid", str);
        linkedHashMap.put("freq", String.valueOf(scanResult.frequency));
        linkedHashMap.put("lvl", String.valueOf(scanResult.level));
        Map<String, String> mapColorUtilsCompanion = g3.ColorUtilsCompanion();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapColorUtilsCompanion.entrySet()) {
            String str2 = scanResult.capabilities;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) entry.getKey(), false, 2, (Object) null)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap.put("caps", CollectionsKt.joinToString$default(linkedHashMap2.values(), ", ", null, null, 0, null, null, 62, null));
        if (Build.VERSION.SDK_INT >= 33) {
            strValueOf = String.valueOf(scanResult.getWifiSsid());
        } else {
            strValueOf = scanResult.SSID;
            Intrinsics.checkNotNullExpressionValue(strValueOf, "");
        }
        linkedHashMap.put("ssid", StringsKt.removeSurrounding(strValueOf, (CharSequence) "\""));
        return linkedHashMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(80:0|2|(2:221|3)|(77:5|17|(7:203|19|(2:20|(2:22|(2:234|231)(2:230|28))(2:227|29))|30|34|(1:36)|37)(1:38)|39|205|40|44|(1:46)|47|199|48|(1:50)(1:52)|53|57|(1:59)|60|225|61|(1:63)(1:64)|(1:(1:(1:(1:(1:(1:(1:(1:98)(1:97))(1:92))(1:88))(1:84))(1:80))(1:76))(1:72))(1:68)|99|103|(1:105)|106|209|107|(1:112)(1:111)|113|117|(1:119)|120|217|121|(1:123)(1:124)|(1:130)(1:129)|131|135|(1:137)|138|213|139|143|(1:145)|146|223|147|151|(1:153)|154|211|155|159|(1:161)|162|219|163|167|(1:169)|170|215|171|(1:173)|174|178|(1:180)|181|201|182|186|(1:188)|189|207|190|194|(1:196)|197|198)(4:6|(1:8)|235|9)|13|(1:15)|16|17|(0)(0)|39|205|40|44|(0)|47|199|48|(0)(0)|53|57|(0)|60|225|61|(0)(0)|(2:66|(2:70|(2:74|(2:78|(2:82|(2:86|(2:90|(4:94|95|98|99)(0))(0))(0))(0))(0))(0))(0))(0)|103|(0)|106|209|107|(3:109|112|113)(0)|117|(0)|120|217|121|(0)(0)|(4:126|128|130|131)(0)|135|(0)|138|213|139|143|(0)|146|223|147|151|(0)|154|211|155|159|(0)|162|219|163|167|(0)|170|215|171|(0)|174|178|(0)|181|201|182|186|(0)|189|207|190|194|(0)|197|198) */
    /* JADX WARN: Can't wrap try/catch for region: R(81:0|2|221|3|(77:5|17|(7:203|19|(2:20|(2:22|(2:234|231)(2:230|28))(2:227|29))|30|34|(1:36)|37)(1:38)|39|205|40|44|(1:46)|47|199|48|(1:50)(1:52)|53|57|(1:59)|60|225|61|(1:63)(1:64)|(1:(1:(1:(1:(1:(1:(1:(1:98)(1:97))(1:92))(1:88))(1:84))(1:80))(1:76))(1:72))(1:68)|99|103|(1:105)|106|209|107|(1:112)(1:111)|113|117|(1:119)|120|217|121|(1:123)(1:124)|(1:130)(1:129)|131|135|(1:137)|138|213|139|143|(1:145)|146|223|147|151|(1:153)|154|211|155|159|(1:161)|162|219|163|167|(1:169)|170|215|171|(1:173)|174|178|(1:180)|181|201|182|186|(1:188)|189|207|190|194|(1:196)|197|198)(4:6|(1:8)|235|9)|13|(1:15)|16|17|(0)(0)|39|205|40|44|(0)|47|199|48|(0)(0)|53|57|(0)|60|225|61|(0)(0)|(2:66|(2:70|(2:74|(2:78|(2:82|(2:86|(2:90|(4:94|95|98|99)(0))(0))(0))(0))(0))(0))(0))(0)|103|(0)|106|209|107|(3:109|112|113)(0)|117|(0)|120|217|121|(0)(0)|(4:126|128|130|131)(0)|135|(0)|138|213|139|143|(0)|146|223|147|151|(0)|154|211|155|159|(0)|162|219|163|167|(0)|170|215|171|(0)|174|178|(0)|181|201|182|186|(0)|189|207|190|194|(0)|197|198) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x021f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0220, code lost:
    
        r12 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x026a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x026b, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02b6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02b7, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x034d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x034e, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x037f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0380, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03cb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03cc, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03fa, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0431, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0432, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0463, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0464, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04c9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04ca, code lost:
    
        r2 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0128, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0129, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0181, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0182, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m1872constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x029a A[Catch: all -> 0x02b6, TryCatch #9 {all -> 0x02b6, blocks: (B:121:0x028c, B:123:0x029a, B:126:0x02a2, B:131:0x02ac), top: B:217:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0424 A[Catch: all -> 0x0431, TryCatch #8 {all -> 0x0431, blocks: (B:171:0x041c, B:173:0x0424, B:174:0x042c), top: B:215:0x041c }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0156 A[Catch: all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:48:0x014a, B:50:0x0156, B:53:0x017c), top: B:199:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b4 A[Catch: all -> 0x021f, TryCatch #13 {all -> 0x021f, blocks: (B:61:0x01a6, B:63:0x01b4, B:66:0x01c2, B:99:0x021a, B:70:0x01cd, B:74:0x01d8, B:78:0x01e3, B:82:0x01ee, B:86:0x01f9, B:90:0x0204, B:95:0x0210), top: B:225:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0219  */
    @Override // x.g2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final x.h2 FlutterError(x.j0 r20) {
        /*
            Method dump skipped, instruction units count: 1282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.e3.FlutterError(x.j0):x.h2");
    }

    public e3(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }
}
