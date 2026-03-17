package androidx.paging;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00028\u00002\u00020\u0001J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\tJ-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n\"\b\b\u0002\u0010\u0003*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\r8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fRF\u0010\u0016\u001a4\b\u0001\u0012\u000b\u0012\t\u0018\u00018\u0001¢\u0006\u0002\b\u0012\u0012\u000b\u0012\t\u0018\u00018\u0001¢\u0006\u0002\b\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\r8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00178\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n0\u001a8\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001d8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010\u0014\u001a\u00020\u001d8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0016\u0010\u001b\u001a\u00020\r8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010\u000fR\u0011\u0010 \u001a\u00020!8\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/SeparatorState;", "", CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Landroidx/paging/PageEvent;", "p0", "IsEnabledMessage", "(Landroidx/paging/PageEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/PageEvent$Insert;", "(Landroidx/paging/PageEvent$Insert;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/TransformablePage;", "ColorUtils", "(Landroidx/paging/TransformablePage;)Landroidx/paging/TransformablePage;", "", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "ToggleMessage", "Lkotlin/jvm/functions/Function3;", "FlutterError", "Landroidx/paging/MutableLoadStateCollection;", "WakelockPlusApi", "Landroidx/paging/MutableLoadStateCollection;", "", "Messages_gKt", "Ljava/util/List;", "", "I", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroidx/paging/TerminalSeparatorType;", "Landroidx/paging/TerminalSeparatorType;"}, k = 1, mv = {1, 4, 2})
final class SeparatorState<R, T extends R> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int ToggleMessage;
    public boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<TransformablePage<T>> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Function3<T, T, Continuation<? super R>, Object> FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLoadStateCollection IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TerminalSeparatorType ToggleMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.paging.SeparatorState, androidx.paging.SeparatorState<R, T extends R>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [androidx.paging.SeparatorState] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(androidx.paging.PageEvent<T> r11, kotlin.coroutines.Continuation<? super androidx.paging.PageEvent<R>> r12) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorState.IsEnabledMessage(androidx.paging.PageEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:165:0x04d2, B:168:0x04e0], limit reached: 301 */
    /* JADX WARN: Path cross not found for [B:189:0x05d1, B:192:0x05df], limit reached: 301 */
    /* JADX WARN: Path cross not found for [B:252:0x07e6, B:255:0x07f3], limit reached: 301 */
    /* JADX WARN: Path cross not found for [B:69:0x02e5, B:75:0x0309], limit reached: 301 */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0629 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0765 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0853 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x08c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x036b  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x0538 -> B:178:0x0547). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:237:0x0766 -> B:17:0x00d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:263:0x0854 -> B:264:0x0855). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(androidx.paging.PageEvent.Insert<T> r22, kotlin.coroutines.Continuation<? super androidx.paging.PageEvent.Insert<R>> r23) {
        /*
            Method dump skipped, instruction units count: 2372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorState.IsEnabledMessage(androidx.paging.PageEvent$Insert, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static <T> TransformablePage<T> ColorUtils(TransformablePage<T> p0) {
        Integer num;
        Integer num2;
        int[] isEnabledMessage = p0.getIsEnabledMessage();
        List listListOf = CollectionsKt.listOf(CollectionsKt.first((List) p0.ColorUtils()), CollectionsKt.last((List) p0.ColorUtils()));
        int flutterError = p0.getFlutterError();
        Integer[] numArr = new Integer[2];
        List<Integer> listColorUtilsCompanion = p0.ColorUtilsCompanion();
        numArr[0] = Integer.valueOf((listColorUtilsCompanion == null || (num2 = (Integer) CollectionsKt.first((List) listColorUtilsCompanion)) == null) ? 0 : num2.intValue());
        List<Integer> listColorUtilsCompanion2 = p0.ColorUtilsCompanion();
        numArr[1] = Integer.valueOf((listColorUtilsCompanion2 == null || (num = (Integer) CollectionsKt.last((List) listColorUtilsCompanion2)) == null) ? CollectionsKt.getLastIndex(p0.ColorUtils()) : num.intValue());
        return new TransformablePage<>(isEnabledMessage, listListOf, flutterError, CollectionsKt.listOf((Object[]) numArr));
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TerminalSeparatorType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TerminalSeparatorType.FULLY_COMPLETE.ordinal()] = 1;
            iArr[TerminalSeparatorType.SOURCE_COMPLETE.ordinal()] = 2;
            int[] iArr2 = new int[TerminalSeparatorType.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[TerminalSeparatorType.FULLY_COMPLETE.ordinal()] = 1;
            iArr2[TerminalSeparatorType.SOURCE_COMPLETE.ordinal()] = 2;
        }
    }
}
