package androidx.compose.ui.semantics;

import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import com.google.firebase.messaging.Constants;
import io.flutter.plugin.editing.SpellCheckPlugin;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u0003H\u008b\u00010\u008a\u0001\"\u0005\b\u0000\u0010\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u0012H\u0000\u001aD\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u0003H\u008b\u00010\u008a\u0001\"\u0005\b\u0000\u0010\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00122!\u0010\u008d\u0001\u001a\u001c\u0012\u0007\u0012\u0005\u0018\u0001H\u008b\u0001\u0012\u0005\u0012\u0003H\u008b\u0001\u0012\u0007\u0012\u0005\u0018\u0001H\u008b\u00010\u008e\u0001H\u0000\u001a4\u0010\u008f\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u0003H\u008b\u00010\u0090\u00010\u008a\u0001\"\u0010\b\u0000\u0010\u008b\u0001*\t\u0012\u0004\u0012\u00020'0\u0091\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u0012H\u0082\b\u001a\u0017\u0010\u0092\u0001\u001a\u0003H\u008b\u0001\"\u0005\b\u0000\u0010\u008b\u0001H\u0002¢\u0006\u0003\u0010\u0093\u0001\u001a+\u0010\u0094\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010\u0099\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010\u009a\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010\u009b\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a\f\u0010\u009c\u0001\u001a\u00030\u0095\u0001*\u00020\u0003\u001a\f\u0010\u009d\u0001\u001a\u00030\u0095\u0001*\u00020\u0003\u001a+\u0010\u009e\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a\u0015\u0010\u009f\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u0007\u0010 \u0001\u001a\u00020\u0012\u001a+\u0010¡\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a9\u0010¢\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u001e\u0010\u0097\u0001\u001a\u0019\u0012\f\u0012\n\u0012\u0005\u0012\u00030¥\u00010¤\u0001\u0012\u0004\u0012\u00020'\u0018\u00010£\u0001\u001a\f\u0010¦\u0001\u001a\u00030\u0095\u0001*\u00020\u0003\u001a$\u0010§\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u0016\u0010¨\u0001\u001a\u0011\u0012\u0005\u0012\u00030©\u0001\u0012\u0005\u0012\u00030ª\u00010£\u0001\u001a1\u0010«\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0097\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'\u0018\u00010£\u0001\u001a\u000e\u0010¬\u0001\u001a\u00030\u0095\u0001*\u00020\u0003H\u0007\u001a+\u0010\u00ad\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a@\u0010®\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u0007\u0010¯\u0001\u001a\u0002052\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001ø\u0001\u0000¢\u0006\u0006\b°\u0001\u0010±\u0001\u001a+\u0010²\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010³\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010´\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010µ\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a+\u0010¶\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a\f\u0010·\u0001\u001a\u00030\u0095\u0001*\u00020\u0003\u001a+\u0010¸\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a\f\u0010¹\u0001\u001a\u00030\u0095\u0001*\u00020\u0003\u001a+\u0010º\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0098\u0001\u001a[\u0010»\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122@\u0010\u0097\u0001\u001a;\u0012\u0016\u0012\u00140~¢\u0006\u000f\b¼\u0001\u0012\n\b\u008c\u0001\u0012\u0005\b\b(½\u0001\u0012\u0016\u0012\u00140~¢\u0006\u000f\b¼\u0001\u0012\n\b\u008c\u0001\u0012\u0005\b\b(¾\u0001\u0012\u0004\u0012\u00020'\u0018\u00010\u008e\u0001\u001a0\u0010¿\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0015\u0010\u0097\u0001\u001a\u0010\u0012\u0005\u0012\u00030ª\u0001\u0012\u0004\u0012\u00020'0£\u0001\u001a\f\u0010À\u0001\u001a\u00030\u0095\u0001*\u00020\u0003\u001a1\u0010Á\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0097\u0001\u001a\u0011\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020'\u0018\u00010£\u0001\u001au\u0010Â\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122Z\u0010\u0097\u0001\u001aU\u0012\u0017\u0012\u00150ª\u0001¢\u0006\u000f\b¼\u0001\u0012\n\b\u008c\u0001\u0012\u0005\b\b(Ä\u0001\u0012\u0017\u0012\u00150ª\u0001¢\u0006\u000f\b¼\u0001\u0012\n\b\u008c\u0001\u0012\u0005\b\b(Å\u0001\u0012\u0016\u0012\u00140'¢\u0006\u000f\b¼\u0001\u0012\n\b\u008c\u0001\u0012\u0005\b\b(Æ\u0001\u0012\u0004\u0012\u00020'\u0018\u00010Ã\u0001\u001a0\u0010k\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0097\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'\u0018\u00010£\u0001\u001a0\u0010v\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0097\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'\u0018\u00010£\u0001\u001a1\u0010Ç\u0001\u001a\u00030\u0095\u0001*\u00020\u00032\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0097\u0001\u001a\u0011\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'\u0018\u00010£\u0001\"/\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t*\u0004\b\u0004\u0010\u0005\"/\u0010\u000b\u001a\u00020\n*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010*\u0004\b\f\u0010\u0005\"(\u0010\u0013\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\";\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f*\u0004\b\u001b\u0010\u0005\"/\u0010!\u001a\u00020 *\u00020\u00032\u0006\u0010\u0000\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&*\u0004\b\"\u0010\u0005\"/\u0010(\u001a\u00020'*\u00020\u00032\u0006\u0010\u0000\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-*\u0004\b)\u0010\u0005\"/\u0010/\u001a\u00020.*\u00020\u00032\u0006\u0010\u0000\u001a\u00020.8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b1\u00102\"\u0004\b3\u00104*\u0004\b0\u0010\u0005\"5\u00106\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058G@GX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\b7\u00108\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=*\u0004\b9\u0010\u0005\"5\u0010>\u001a\u00020'*\u00020\u00032\u0006\u0010\u0000\u001a\u00020'8F@FX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\b?\u00108\u001a\u0004\b>\u0010+\"\u0004\bA\u0010-*\u0004\b@\u0010\u0005\"/\u0010B\u001a\u00020'*\u00020\u00032\u0006\u0010\u0000\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bB\u0010+\"\u0004\bD\u0010-*\u0004\bC\u0010\u0005\"/\u0010E\u001a\u00020'*\u00020\u00032\u0006\u0010\u0000\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bE\u0010+\"\u0004\bG\u0010-*\u0004\bF\u0010\u0005\"/\u0010I\u001a\u00020H*\u00020\u00032\u0006\u0010\u0000\u001a\u00020H8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bK\u0010;\"\u0004\bL\u0010=*\u0004\bJ\u0010\u0005\"/\u0010M\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bO\u0010\u0015\"\u0004\bP\u0010\u0017*\u0004\bN\u0010\u0005\"/\u0010R\u001a\u00020Q*\u00020\u00032\u0006\u0010\u0000\u001a\u00020Q8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W*\u0004\bS\u0010\u0005\"/\u0010Y\u001a\u00020X*\u00020\u00032\u0006\u0010\u0000\u001a\u00020X8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b[\u0010;\"\u0004\b\\\u0010=*\u0004\bZ\u0010\u0005\"/\u0010]\u001a\u00020'*\u00020\u00032\u0006\u0010\u0000\u001a\u00020'8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b_\u0010+\"\u0004\b`\u0010-*\u0004\b^\u0010\u0005\"/\u0010a\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bc\u0010\u0015\"\u0004\bd\u0010\u0017*\u0004\bb\u0010\u0005\"/\u0010e\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bg\u0010\u0015\"\u0004\bh\u0010\u0017*\u0004\bf\u0010\u0005\"(\u0010i\u001a\u00020 *\u00020\u00032\u0006\u0010\u0011\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010$\"\u0004\bk\u0010&\"/\u0010m\u001a\u00020l*\u00020\u00032\u0006\u0010\u0000\u001a\u00020l8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r*\u0004\bn\u0010\u0005\"/\u0010s\u001a\u00020 *\u00020\u00032\u0006\u0010\u0000\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bu\u0010$\"\u0004\bv\u0010&*\u0004\bt\u0010\u0005\"/\u0010x\u001a\u00020w*\u00020\u00032\u0006\u0010\u0000\u001a\u00020w8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}*\u0004\by\u0010\u0005\"4\u0010\u007f\u001a\u00020~*\u00020\u00032\u0006\u0010\u0000\u001a\u00020~8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001*\u0005\b\u0080\u0001\u0010\u0005\"3\u0010\u0085\u0001\u001a\u00020.*\u00020\u00032\u0006\u0010\u0000\u001a\u00020.8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0087\u0001\u00102\"\u0005\b\u0088\u0001\u00104*\u0005\b\u0086\u0001\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006È\u0001"}, d2 = {"<set-?>", "Landroidx/compose/ui/semantics/CollectionInfo;", "collectionInfo", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "getCollectionInfo$delegate", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/Object;", "getCollectionInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", "setCollectionInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/CollectionInfo;)V", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "collectionItemInfo", "getCollectionItemInfo$delegate", "getCollectionItemInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", "setCollectionItemInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/CollectionItemInfo;)V", "value", "", "contentDescription", "getContentDescription", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", "setContentDescription", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;)V", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "customActions", "getCustomActions$delegate", "getCustomActions", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", "setCustomActions", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/util/List;)V", "Landroidx/compose/ui/text/AnnotatedString;", "editableText", "getEditableText$delegate", "getEditableText", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", "setEditableText", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/text/AnnotatedString;)V", "", "focused", "getFocused$delegate", "getFocused", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", "setFocused", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Z)V", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "horizontalScrollAxisRange", "getHorizontalScrollAxisRange$delegate", "getHorizontalScrollAxisRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", "setHorizontalScrollAxisRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "getImeAction$annotations", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "getImeAction$delegate", "getImeAction", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", "setImeAction-4L7nppU", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;I)V", "isContainer", "isContainer$annotations", "isContainer$delegate", "setContainer", "isShowingTextSubstitution", "isShowingTextSubstitution$delegate", "setShowingTextSubstitution", "isTraversalGroup", "isTraversalGroup$delegate", "setTraversalGroup", "Landroidx/compose/ui/semantics/LiveRegionMode;", "liveRegion", "getLiveRegion$delegate", "getLiveRegion", "setLiveRegion-hR3wRGc", "paneTitle", "getPaneTitle$delegate", "getPaneTitle", "setPaneTitle", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "progressBarRangeInfo", "getProgressBarRangeInfo$delegate", "getProgressBarRangeInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "setProgressBarRangeInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/ProgressBarRangeInfo;)V", "Landroidx/compose/ui/semantics/Role;", "role", "getRole$delegate", "getRole", "setRole-kuIjeqM", "selected", "getSelected$delegate", "getSelected", "setSelected", "stateDescription", "getStateDescription$delegate", "getStateDescription", "setStateDescription", "testTag", "getTestTag$delegate", "getTestTag", "setTestTag", "text", "getText", "setText", "Landroidx/compose/ui/text/TextRange;", "textSelectionRange", "getTextSelectionRange$delegate", "getTextSelectionRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", "setTextSelectionRange-FDrldGo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;J)V", "textSubstitution", "getTextSubstitution$delegate", "getTextSubstitution", "setTextSubstitution", "Landroidx/compose/ui/state/ToggleableState;", "toggleableState", "getToggleableState$delegate", "getToggleableState", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", "setToggleableState", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/state/ToggleableState;)V", "", "traversalIndex", "getTraversalIndex$delegate", "getTraversalIndex", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", "setTraversalIndex", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;F)V", "verticalScrollAxisRange", "getVerticalScrollAxisRange$delegate", "getVerticalScrollAxisRange", "setVerticalScrollAxisRange", "AccessibilityKey", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "T", "name", "mergePolicy", "Lkotlin/Function2;", "ActionPropertyKey", "Landroidx/compose/ui/semantics/AccessibilityAction;", "Lkotlin/Function;", "throwSemanticsGetNotSupported", "()Ljava/lang/Object;", "clearTextSubstitution", "", "label", "action", "Lkotlin/Function0;", "collapse", "copyText", "cutText", "dialog", "disabled", "dismiss", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "description", "expand", "getTextLayoutResult", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "heading", "indexForKey", "mapping", "", "", "insertTextAtCursor", "invisibleToUser", "onClick", "onImeAction", "imeActionType", "onImeAction-9UiTYpY", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "onLongClick", "pageDown", "pageLeft", "pageRight", "pageUp", "password", "pasteText", "popup", "requestFocus", "scrollBy", "Lkotlin/ParameterName;", "x", "y", "scrollToIndex", "selectableGroup", "setProgress", "setSelection", "Lkotlin/Function3;", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "relativeToOriginalText", "showTextSubstitution", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SemanticsPropertiesKt {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    public static final <T> SemanticsPropertyKey<T> IsEnabledMessageCompanion(String str) {
        return new SemanticsPropertyKey<>(str);
    }

    public static final <T> SemanticsPropertyKey<T> IsEnabledMessage(String str, Function2<? super T, ? super T, ? extends T> function2) {
        return new SemanticsPropertyKey<>(str, true, function2);
    }

    public static final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.ColorUtils, CollectionsKt.listOf(str));
    }

    static {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties4 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties5 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties6 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties7 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties8 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties9 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties10 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties11 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties12 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties13 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties14 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties15 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties16 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties17 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties18 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties19 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties20 = SemanticsProperties.INSTANCE;
        SemanticsProperties semanticsProperties21 = SemanticsProperties.INSTANCE;
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
    }

    public static final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<String> semanticsPropertyKeyICustomTabsServiceDefault = SemanticsProperties.ICustomTabsServiceDefault();
        KProperty<Object> kProperty = ColorUtils[0];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsServiceDefault, str);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, ProgressBarRangeInfo progressBarRangeInfo) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<ProgressBarRangeInfo> semanticsPropertyKey_CREATION = SemanticsProperties._CREATION();
        KProperty<Object> kProperty = ColorUtils[1];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKey_CREATION, progressBarRangeInfo);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<String> semanticsPropertyKeyICustomTabsCallback = SemanticsProperties.ICustomTabsCallback();
        KProperty<Object> kProperty = ColorUtils[2];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsCallback, str);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.FlutterError(), Unit.INSTANCE);
    }

    public static final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver, int i) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<LiveRegionMode> semanticsPropertyKey_BOUNDARY = SemanticsProperties._BOUNDARY();
        KProperty<Object> kProperty = ColorUtils[3];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKey_BOUNDARY, LiveRegionMode.FlutterError(i));
    }

    public static final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Boolean> semanticsPropertyKeyToggleMessage = SemanticsProperties.ToggleMessage();
        KProperty<Object> kProperty = ColorUtils[4];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyToggleMessage, Boolean.valueOf(z));
    }

    public static final void Messages_gKt(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Boolean> semanticsPropertyKeyCoroutineDebuggingKt = SemanticsProperties.CoroutineDebuggingKt();
        KProperty<Object> kProperty = ColorUtils[5];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyCoroutineDebuggingKt, Boolean.TRUE);
    }

    public static final void ToggleMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Boolean> semanticsPropertyKeyCoroutineDebuggingKt = SemanticsProperties.CoroutineDebuggingKt();
        KProperty<Object> kProperty = ColorUtils[6];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyCoroutineDebuggingKt, Boolean.TRUE);
    }

    public static final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, float f) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Float> semanticsPropertyKeyICustomTabsServiceStubProxy = SemanticsProperties.ICustomTabsServiceStubProxy();
        KProperty<Object> kProperty = ColorUtils[7];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsServiceStubProxy, Float.valueOf(f));
    }

    public static final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver, ScrollAxisRange scrollAxisRange) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<ScrollAxisRange> semanticsPropertyKeyWakelockPlusApiCompanion = SemanticsProperties.WakelockPlusApiCompanion();
        KProperty<Object> kProperty = ColorUtils[8];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyWakelockPlusApiCompanion, scrollAxisRange);
    }

    public static final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, ScrollAxisRange scrollAxisRange) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<ScrollAxisRange> semanticsPropertyKeyIEngagementSignalsCallbackStub = SemanticsProperties.IEngagementSignalsCallbackStub();
        KProperty<Object> kProperty = ColorUtils[9];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyIEngagementSignalsCallbackStub, scrollAxisRange);
    }

    public static final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.WakelockPlusApiCompanionExternalSyntheticLambda0(), Unit.INSTANCE);
    }

    public static final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.WakelockPlusApiCompanionExternalSyntheticLambda1(), Unit.INSTANCE);
    }

    public static final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, int i) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Role> semanticsPropertyKey = SemanticsProperties.ICustomTabsCallbackStubProxy;
        KProperty<Object> kProperty = ColorUtils[10];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKey, Role.IsEnabledMessageCompanion(i));
    }

    public static final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<String> semanticsPropertyKeyICustomTabsService = SemanticsProperties.ICustomTabsService();
        KProperty<Object> kProperty = ColorUtils[11];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsService, str);
    }

    public static final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, AnnotatedString annotatedString) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.ICustomTabsService_Parcel, CollectionsKt.listOf(annotatedString));
    }

    public static final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, AnnotatedString annotatedString) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<AnnotatedString> semanticsPropertyKeyICustomTabsServiceStub = SemanticsProperties.ICustomTabsServiceStub();
        KProperty<Object> kProperty = ColorUtils[12];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsServiceStub, annotatedString);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Boolean> semanticsPropertyKeyArtificialStackFrames = SemanticsProperties.ArtificialStackFrames();
        KProperty<Object> kProperty = ColorUtils[13];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyArtificialStackFrames, Boolean.valueOf(z));
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, AnnotatedString annotatedString) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<AnnotatedString> semanticsPropertyKeyColorUtils = SemanticsProperties.ColorUtils();
        KProperty<Object> kProperty = ColorUtils[14];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyColorUtils, annotatedString);
    }

    public static final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, long j) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<TextRange> semanticsPropertyKeyICustomTabsService_Parcel = SemanticsProperties.ICustomTabsService_Parcel();
        KProperty<Object> kProperty = ColorUtils[15];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsService_Parcel, TextRange.ColorUtilsCompanion(j));
    }

    public static final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Boolean> semanticsPropertyKeyICustomTabsCallbackStubProxy = SemanticsProperties.ICustomTabsCallbackStubProxy();
        KProperty<Object> kProperty = ColorUtils[17];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyICustomTabsCallbackStubProxy, Boolean.valueOf(z));
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, CollectionInfo collectionInfo) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<CollectionInfo> semanticsPropertyKeyIsEnabledMessage = SemanticsProperties.IsEnabledMessage();
        KProperty<Object> kProperty = ColorUtils[18];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyIsEnabledMessage, collectionInfo);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, ToggleableState toggleableState) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<ToggleableState> semanticsPropertyKeyIEngagementSignalsCallbackDefault = SemanticsProperties.IEngagementSignalsCallbackDefault();
        KProperty<Object> kProperty = ColorUtils[20];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyIEngagementSignalsCallbackDefault, toggleableState);
    }

    public static final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.ICustomTabsCallbackDefault(), Unit.INSTANCE);
    }

    public static final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.Messages_gKt(), str);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1<Object, Integer> function1) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.WakelockPlusApiCodec(), function1);
    }

    public static final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.ICustomTabsCallbackStub(), Unit.INSTANCE);
    }

    public static final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, List<CustomAccessibilityAction> list) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        SemanticsPropertyKey<List<CustomAccessibilityAction>> semanticsPropertyKeyFlutterError = SemanticsActions.FlutterError();
        KProperty<Object> kProperty = ColorUtils[21];
        semanticsPropertyReceiver.ColorUtilsCompanion(semanticsPropertyKeyFlutterError, list);
    }

    public static final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0<Boolean> function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ToggleMessageCompanion(), new AccessibilityAction(str, function0));
    }

    public static final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0<Boolean> function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCompanionExternalSyntheticLambda0(), new AccessibilityAction(str, function0));
    }

    public static final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0<Boolean> function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCompanion(), new AccessibilityAction(str, function0));
    }

    public static final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0<Boolean> function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.IsEnabledMessageCompanion(), new AccessibilityAction(str, function0));
    }

    public static final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0<Boolean> function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ToggleMessage(), new AccessibilityAction(str, function0));
    }

    public static final /* synthetic */ Object FlutterError() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static /* synthetic */ void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ColorUtilsCompanion(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.IsEnabledMessageCompanion(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ColorUtils(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.IsEnabledMessage(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ToggleMessage(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCompanion(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApi(), new AccessibilityAction(null, function1));
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.Messages_gKt(), new AccessibilityAction(null, function1));
    }

    public static /* synthetic */ void ToggleMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ToggleMessageCompanion(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, int i, Function0 function0) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsProperties.ToggleMessageCompanion(), ImeAction.FlutterError(i));
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCompanioncodec2(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void WakelockPlusApi(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCompanionExternalSyntheticLambda0(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void Messages_gKt(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ArtificialStackFrames(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void ToggleMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCodec(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.WakelockPlusApiCompanionExternalSyntheticLambda1(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void WakelockPlusApiCodec(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsCallback(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions._BOUNDARY(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(SemanticsPropertyReceiver semanticsPropertyReceiver, Function0 function0) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsCallbackDefault(), new AccessibilityAction(null, function0));
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function2 function2) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.CoroutineDebuggingKt(), new AccessibilityAction(null, function2));
    }

    public static /* synthetic */ void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions._CREATION(), new AccessibilityAction(null, function1));
    }

    public static /* synthetic */ void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsServiceDefault(), new AccessibilityAction(null, function1));
    }

    public static /* synthetic */ void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function3 function3) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsCallbackStubProxy(), new AccessibilityAction(null, function3));
    }

    public static /* synthetic */ void ToggleMessage(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsCallback_Parcel(), new AccessibilityAction(null, function1));
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsService(), new AccessibilityAction(null, function1));
    }

    public static /* synthetic */ void ToggleMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        semanticsPropertyReceiver.ColorUtilsCompanion(SemanticsActions.ICustomTabsCallbackStub(), new AccessibilityAction(null, function1));
    }
}
