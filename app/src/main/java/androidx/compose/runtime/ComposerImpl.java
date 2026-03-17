package androidx.compose.runtime;

import androidx.collection.MutableIntIntMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GroupKind;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.FixupList;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.IdentityArrayMap;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.collection.IntMap;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.PersistentCompositionLocalMapKt;
import androidx.compose.runtime.snapshots.ListUtilsKt;
import androidx.compose.runtime.tooling.CompositionData;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0004º\u0001»\u0001BI\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0019\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u00162\u0006\u0010\u0003\u001a\u00028\u00002\u001d\u0010\u0005\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0002\b\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001b\u001a\u00020\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b\u001b\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001eH\u0017¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\"H\u0017¢\u0006\u0004\b \u0010#J\u0017\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020$H\u0017¢\u0006\u0004\b\u001b\u0010%J\u0017\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020&H\u0017¢\u0006\u0004\b\u001b\u0010'J\u0019\u0010(\u001a\u00020\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b(\u0010\u001fJ\u000f\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010\u0014J\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010\u0014J'\u0010*\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010+J#\u0010(\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016¢\u0006\u0004\b(\u0010-J\u000f\u0010.\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010\u0014J#\u0010(\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00162\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0004\b(\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u0017\u0010*\u001a\u0002012\u0006\u0010\u0003\u001a\u00020$H\u0002¢\u0006\u0004\b*\u00104J\u000f\u00105\u001a\u00020\u0012H\u0000¢\u0006\u0004\b5\u0010\u0014J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001eH\u0017¢\u0006\u0004\b*\u00106J\u000f\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0014J@\u0010(\u001a\u00020\u00122\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u000208\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u000109072\u0013\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010/¢\u0006\u0002\b:H\u0002¢\u0006\u0004\b(\u0010;J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010<J\u000f\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0019\u00106J\u000f\u0010\u0019\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010=\u001a\u00020\u0012H\u0017¢\u0006\u0004\b=\u0010\u0014J\u000f\u0010>\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010\u0014J\u000f\u0010?\u001a\u00020\u0012H\u0016¢\u0006\u0004\b?\u0010\u0014J\u000f\u0010@\u001a\u00020\u0012H\u0016¢\u0006\u0004\b@\u0010\u0014J\u000f\u0010A\u001a\u00020\u0012H\u0017¢\u0006\u0004\bA\u0010\u0014J\u0011\u0010C\u001a\u0004\u0018\u00010BH\u0017¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0012H\u0016¢\u0006\u0004\bE\u0010\u0014J\u000f\u0010F\u001a\u00020\u0012H\u0002¢\u0006\u0004\bF\u0010\u0014J!\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\b\u0019\u0010HJ%\u0010*\u001a\u00020\u00122\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030I2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b*\u0010JJ9\u0010(\u001a\u00020\u00122\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0I2\u0006\u0010\u0005\u001a\u0002012\b\u0010\u0007\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\u001eH\u0002¢\u0006\u0004\b(\u0010KJ\u0011\u0010L\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\bL\u0010MJ/\u0010 \u001a\u00020$2\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020$2\u0006\u0010\n\u001a\u00020$H\u0002¢\u0006\u0004\b \u0010NJ+\u0010(\u001a\u00020\u001e2\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u000208\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010907H\u0000¢\u0006\u0004\b(\u0010OJc\u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010P2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010$2 \u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000208\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001090R0Q2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0002¢\u0006\u0004\b \u0010SJ\u000f\u0010T\u001a\u00020\u0012H\u0002¢\u0006\u0004\bT\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u000201H\u0002¢\u0006\u0004\b\u0019\u0010UJ\u001d\u0010\u0019\u001a\u00020\u00122\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00120/H\u0016¢\u0006\u0004\b\u0019\u00100J'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020$H\u0002¢\u0006\u0004\b\u001b\u0010VJ\u0017\u0010*\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020WH\u0016¢\u0006\u0004\b*\u0010XJ\u0011\u0010Y\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bY\u0010MJ\u000f\u0010Z\u001a\u00020\u0012H\u0002¢\u0006\u0004\bZ\u0010\u0014J\u000f\u0010[\u001a\u00020\u0012H\u0002¢\u0006\u0004\b[\u0010\u0014J\u000f\u0010\\\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\\\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020]H\u0017¢\u0006\u0004\b\u001b\u0010^J6\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0007\u001a\u00020_2\b\u0010\n\u001a\u0004\u0018\u00010\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010`J\u000f\u0010a\u001a\u00020\u0012H\u0017¢\u0006\u0004\ba\u0010\u0014J!\u0010*\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b*\u0010bJ\u000f\u0010c\u001a\u00020\u0012H\u0016¢\u0006\u0004\bc\u0010\u0014J\u001b\u0010 \u001a\u00020\u00122\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030dH\u0016¢\u0006\u0004\b \u0010eJ#\u0010 \u001a\u00020\u00122\u0012\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030d0fH\u0016¢\u0006\u0004\b \u0010gJ!\u0010(\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b(\u0010hJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$H\u0017¢\u0006\u0004\b(\u0010iJ\u0017\u0010 \u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020$H\u0017¢\u0006\u0004\b \u0010jJ!\u0010*\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b*\u0010kJ\u000f\u0010l\u001a\u00020\u0012H\u0016¢\u0006\u0004\bl\u0010\u0014J!\u0010*\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u0002082\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b*\u0010mJ\u0019\u0010\u0019\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u0019\u0010kJ+\u0010(\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b(\u0010nJ+\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001b\u0010nJ\u001f\u0010(\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010<J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b\u001b\u0010<J\u001f\u0010\u001b\u001a\u0002012\u0006\u0010\u0003\u001a\u0002012\u0006\u0010\u0005\u001a\u000201H\u0002¢\u0006\u0004\b\u001b\u0010oJ\u0019\u0010 \u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010kJ\u0019\u0010@\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b@\u0010kJ\u0017\u0010\u0019\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020$H\u0002¢\u0006\u0004\b\u0019\u0010pJ\u000f\u0010q\u001a\u00020\u0012H\u0016¢\u0006\u0004\bq\u0010\u0014R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u001e\u0010(\u001a\u0006\u0012\u0002\b\u00030\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0014\u0010\u0019\u001a\u00020x8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010 \u001a\u00020{8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010|R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010}R\u0016\u0010>\u001a\u00020$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010~R\u001d\u0010@\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010=\u001a\u00030\u0083\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010?\u001a\u00020$8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010~R&\u0010A\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020$8\u0017@RX\u0097\u000e¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010~\u001a\u0005\br\u0010\u0088\u0001R\u0016\u0010v\u001a\u00030\u0089\u00018WX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u008a\u0001R\u0018\u0010C\u001a\u0004\u0018\u0001088AX\u0080\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0084\u0001\u001a\u00020\u001e8WX\u0096\u0004¢\u0006\u0007\u001a\u0005\bt\u0010\u008d\u0001R\u0018\u0010y\u001a\u0004\u0018\u00010\u000b8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u001b\u0010}R\u0016\u0010E\u001a\u00030\u008e\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bc\u0010\u008f\u0001R\u0016\u0010t\u001a\u00030\u0090\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bY\u0010\u0091\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\ba\u0010\u0092\u0001R\u0018\u0010\u0093\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\\\u0010\u0092\u0001R\u0016\u0010\u007f\u001a\u00020$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010~R\u0018\u0010r\u001a\u00030\u0090\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b.\u0010\u0091\u0001R\u0017\u0010a\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010\u0092\u0001R\u0018\u0010c\u001a\u00030\u0094\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bl\u0010\u0095\u0001R\u0018\u0010Y\u001a\u00030\u0096\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bq\u0010\u0097\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00068\u0000@\u0000X\u0081\f¢\u0006\u0007\n\u0005\b>\u0010\u0098\u0001R(\u0010\\\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001e8\u0017@RX\u0097\u000e¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u008d\u0001R\u001c\u0010.\u001a\t\u0012\u0004\u0012\u0002080\u0099\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b5\u0010\u009a\u0001R\u001d\u0010\u0013\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b2\u0010\u009d\u0001R\u001f\u0010q\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001e8\u0001@BX\u0081\u000e¢\u0006\u0007\n\u0005\bA\u0010\u0092\u0001R\u001f\u0010l\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001e8\u0000@BX\u0081\u000e¢\u0006\u0007\n\u0005\b?\u0010\u0092\u0001R\u0016\u0010)\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u0010}R\u001b\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b@\u0010\u009f\u0001R\u001b\u0010\u0081\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bF\u0010¡\u0001R\u0018\u0010F\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0092\u0001R\u0017\u00105\u001a\u00020$8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010~R\u0018\u00102\u001a\u00030\u0090\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b[\u0010\u0091\u0001R\u0015\u0010[\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bE\u0010£\u0001R\u0018\u0010¢\u0001\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bZ\u0010¤\u0001R\u0019\u0010Z\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bT\u0010¥\u0001R\u001e\u0010T\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010G0\u0099\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bL\u0010\u009a\u0001R\u001a\u0010L\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¤\u0001R\"\u0010©\u0001\u001a\u000b\u0012\u0004\u0012\u000201\u0018\u00010§\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010¨\u0001R\u0019\u0010«\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bª\u0001\u0010\u0092\u0001R\u0018\u0010¦\u0001\u001a\u00030\u0090\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b©\u0001\u0010\u0091\u0001R\u0019\u0010®\u0001\u001a\u00030¬\u00018\u0001@\u0001X\u0081\f¢\u0006\u0007\n\u0005\by\u0010\u00ad\u0001R\u0019\u0010ª\u0001\u001a\u0004\u0018\u00010W8WX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010¯\u0001R\u0018\u0010°\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bv\u0010\u0092\u0001R\u0017\u0010±\u0001\u001a\u00020$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010~R\u0017\u0010²\u0001\u001a\u00020\u001e8WX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u008d\u0001R\u0017\u0010³\u0001\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0098\u0001R\u0019\u0010´\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b«\u0001\u0010\u0092\u0001R\u0018\u0010µ\u0001\u001a\u00030\u0090\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b®\u0001\u0010\u0091\u0001R\u001a\u0010¸\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b°\u0001\u0010·\u0001R\u0019\u0010¹\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0092\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/Composer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/CompositionContext;", "p1", "Landroidx/compose/runtime/SlotTable;", "p2", "", "Landroidx/compose/runtime/RememberObserver;", "p3", "Landroidx/compose/runtime/changelist/ChangeList;", "p4", "p5", "Landroidx/compose/runtime/ControlledComposition;", "p6", "<init>", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/SlotTable;Ljava/util/Set;Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/ControlledComposition;)V", "", "IEngagementSignalsCallbackDefault", "()V", "V", "T", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/CompositionContext;", "", "", "(Ljava/lang/Object;)Z", "FlutterError", "(Z)Z", "", "(F)Z", "", "(I)Z", "", "(J)Z", "IsEnabledMessage", "ICustomTabsService_Parcel", "ColorUtils", "(III)I", "Landroidx/compose/runtime/CompositionLocal;", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "ICustomTabsServiceStub", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "IEngagementSignalsCallbackStub", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "(I)Landroidx/compose/runtime/PersistentCompositionLocalMap;", "IEngagementSignalsCallbackStubProxy", "(Z)V", "Landroidx/compose/runtime/collection/IdentityArrayMap;", "Landroidx/compose/runtime/RecomposeScopeImpl;", "Landroidx/compose/runtime/collection/IdentityArraySet;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/runtime/collection/IdentityArrayMap;Lkotlin/jvm/functions/Function2;)V", "(II)V", "WakelockPlusApi", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "Landroidx/compose/runtime/ScopeUpdateScope;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Landroidx/compose/runtime/ScopeUpdateScope;", "ArtificialStackFrames", "IPostMessageServiceDefault", "Landroidx/compose/runtime/Pending;", "(ZLandroidx/compose/runtime/Pending;)V", "Landroidx/compose/runtime/MovableContent;", "(Landroidx/compose/runtime/MovableContent;Ljava/lang/Object;)V", "(Landroidx/compose/runtime/MovableContent;Landroidx/compose/runtime/PersistentCompositionLocalMap;Ljava/lang/Object;Z)V", "IPostMessageService_Parcel", "()Ljava/lang/Object;", "(IIII)I", "(Landroidx/compose/runtime/collection/IdentityArrayMap;)Z", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "Lkotlin/Pair;", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/ControlledComposition;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ITrustedWebActivityCallback", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "(III)V", "Landroidx/compose/runtime/RecomposeScope;", "(Landroidx/compose/runtime/RecomposeScope;)V", "ICustomTabsCallback_Parcel", "ITrustedWebActivityCallbackDefault", "IPostMessageServiceStub", "ICustomTabsCallbackStub", "", "(Ljava/lang/String;)V", "Landroidx/compose/runtime/GroupKind;", "(ILjava/lang/Object;ILjava/lang/Object;)V", "ICustomTabsCallbackStubProxy", "(ILjava/lang/Object;)V", "ICustomTabsService", "Landroidx/compose/runtime/ProvidedValue;", "(Landroidx/compose/runtime/ProvidedValue;)V", "", "([Landroidx/compose/runtime/ProvidedValue;)V", "(ZLjava/lang/Object;)V", "(I)V", "(I)Landroidx/compose/runtime/Composer;", "(Ljava/lang/Object;)V", "ICustomTabsServiceStubProxy", "(Landroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)Z", "(ILjava/lang/Object;Ljava/lang/Object;)V", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;Landroidx/compose/runtime/PersistentCompositionLocalMap;)Landroidx/compose/runtime/PersistentCompositionLocalMap;", "(I)I", "IEngagementSignalsCallback", "ICustomTabsCallback", "Ljava/util/Set;", "_CREATION", "Landroidx/compose/runtime/Applier;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Landroidx/compose/runtime/Applier;", "Lkotlin/coroutines/CoroutineContext;", "WakelockPlusApiCodec", "()Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "Landroidx/compose/runtime/changelist/ChangeList;", "I", "CoroutineDebuggingKt", "Landroidx/compose/runtime/ControlledComposition;", "IPostMessageService", "()Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/tooling/CompositionData;", "WakelockPlusApiCompanioncodec2", "()Landroidx/compose/runtime/tooling/CompositionData;", "_BOUNDARY", "ICustomTabsServiceDefault", "()I", "Landroidx/compose/runtime/CompositionLocalMap;", "()Landroidx/compose/runtime/CompositionLocalMap;", "IEngagementSignalsCallback_Parcel", "()Landroidx/compose/runtime/RecomposeScopeImpl;", "()Z", "Landroidx/compose/runtime/ComposerImpl$derivedStateObserver$1;", "Landroidx/compose/runtime/ComposerImpl$derivedStateObserver$1;", "Landroidx/compose/runtime/IntStack;", "Landroidx/compose/runtime/IntStack;", "Z", "ICustomTabsCallbackDefault", "Landroidx/compose/runtime/Anchor;", "Landroidx/compose/runtime/Anchor;", "Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/Stack;", "Landroidx/compose/runtime/Stack;", "", "Landroidx/compose/runtime/Invalidation;", "Ljava/util/List;", "", "[I", "Landroidx/collection/MutableIntIntMap;", "Landroidx/collection/MutableIntIntMap;", "IPostMessageServiceStubProxy", "Landroidx/compose/runtime/CompositionContext;", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "Landroidx/compose/runtime/Pending;", "ITrustedWebActivityServiceDefault", "Landroidx/compose/runtime/collection/IntMap;", "Landroidx/compose/runtime/collection/IntMap;", "ITrustedWebActivityCallback_Parcel", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallbackStubProxy", "Landroidx/compose/runtime/SlotReader;", "Landroidx/compose/runtime/SlotReader;", "ITrustedWebActivityService", "()Landroidx/compose/runtime/RecomposeScope;", "ITrustedWebActivityServiceStub", "ITrustedWebActivityServiceStubProxy", "INotificationSideChannel", "INotificationSideChannelDefault", "ITrustedWebActivityService_Parcel", "RemoteActionCompatParcelizer", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/SlotWriter;", "INotificationSideChannelStubProxy", "INotificationSideChannel_Parcel", "CompositionContextHolder", "CompositionContextImpl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposerImpl implements Composer {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    final CompositionContext IPostMessageServiceStub;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final ComposerChangeListWriter FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int ToggleMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final ControlledComposition WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    ChangeList IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Set<RememberObserver> ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    final SlotTable INotificationSideChannelDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private boolean _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private Anchor ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private FixupList ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private boolean IPostMessageServiceDefault;

    /* JADX INFO: renamed from: INotificationSideChannelDefault, reason: from kotlin metadata */
    private boolean INotificationSideChannel_Parcel;

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private MutableIntIntMap IPostMessageService;

    /* JADX INFO: renamed from: IPostMessageServiceStubProxy, reason: from kotlin metadata */
    private int IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback, reason: from kotlin metadata */
    private Pending ITrustedWebActivityCallbackDefault;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStub, reason: from kotlin metadata */
    private boolean ITrustedWebActivityCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStubProxy, reason: from kotlin metadata */
    private boolean ITrustedWebActivityService_Parcel;

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private final IntStack RemoteActionCompatParcelizer;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private PersistentCompositionLocalMap IPostMessageService_Parcel;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStub, reason: from kotlin metadata */
    private SlotWriter INotificationSideChannelStubProxy;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    ChangeList WakelockPlusApiCodec;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    boolean IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public boolean ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public SlotTable ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    ChangeList ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public SlotReader ITrustedWebActivityService;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    int[] IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    boolean ITrustedWebActivityServiceStub;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    IntMap<PersistentCompositionLocalMap> ITrustedWebActivityCallback_Parcel;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final Applier<?> IsEnabledMessage;

    /* JADX INFO: renamed from: IPostMessageService_Parcel, reason: from kotlin metadata */
    private final Stack<Pending> ITrustedWebActivityCallback = new Stack<>();

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private IntStack IEngagementSignalsCallbackStub = new IntStack();

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private IntStack ICustomTabsCallback = new IntStack();

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStub, reason: from kotlin metadata */
    private final List<Invalidation> IEngagementSignalsCallbackDefault = new ArrayList();

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final IntStack _CREATION = new IntStack();

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private PersistentCompositionLocalMap IPostMessageServiceStubProxy = PersistentCompositionLocalMapKt.ColorUtilsCompanion();

    /* JADX INFO: renamed from: ITrustedWebActivityCallback_Parcel, reason: from kotlin metadata */
    private final IntStack ITrustedWebActivityServiceDefault = new IntStack();

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    int ITrustedWebActivityServiceStubProxy = -1;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final ComposerImpl$derivedStateObserver$1 ArtificialStackFrames = new DerivedStateObserver() { // from class: androidx.compose.runtime.ComposerImpl$derivedStateObserver$1
        @Override // androidx.compose.runtime.DerivedStateObserver
        public final void IsEnabledMessageCompanion() {
            ComposerImpl composerImpl = this.IsEnabledMessage;
            composerImpl.ToggleMessageCompanion--;
        }

        @Override // androidx.compose.runtime.DerivedStateObserver
        public final void FlutterError() {
            this.IsEnabledMessage.ToggleMessageCompanion++;
        }
    };

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private final Stack<RecomposeScopeImpl> ICustomTabsServiceStub = new Stack<>();

    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.runtime.ComposerImpl$derivedStateObserver$1] */
    public ComposerImpl(Applier<?> applier, CompositionContext compositionContext, SlotTable slotTable, Set<RememberObserver> set, ChangeList changeList, ChangeList changeList2, ControlledComposition controlledComposition) {
        this.IsEnabledMessage = applier;
        this.IPostMessageServiceStub = compositionContext;
        this.INotificationSideChannelDefault = slotTable;
        this.ColorUtils = set;
        this.IsEnabledMessageCompanion = changeList;
        this.ICustomTabsService_Parcel = changeList2;
        this.WakelockPlusApiCompanion = controlledComposition;
        SlotReader slotReaderFlutterError = slotTable.FlutterError();
        slotReaderFlutterError.FlutterError = true;
        slotReaderFlutterError.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError, slotReaderFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.ITrustedWebActivityService = slotReaderFlutterError;
        SlotTable slotTable2 = new SlotTable();
        this.ICustomTabsServiceDefault = slotTable2;
        SlotWriter slotWriterColorUtils = slotTable2.ColorUtils();
        slotWriterColorUtils.IsEnabledMessageCompanion();
        this.INotificationSideChannelStubProxy = slotWriterColorUtils;
        this.FlutterError = new ComposerChangeListWriter(this, this.IsEnabledMessageCompanion);
        SlotReader slotReaderFlutterError2 = this.ICustomTabsServiceDefault.FlutterError();
        try {
            Anchor anchorIsEnabledMessage = slotReaderFlutterError2.IsEnabledMessage(0);
            slotReaderFlutterError2.FlutterError = true;
            slotReaderFlutterError2.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError2, slotReaderFlutterError2.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ICustomTabsService = anchorIsEnabledMessage;
            this.ICustomTabsCallback_Parcel = new FixupList();
            this.ICustomTabsCallbackStubProxy = true;
            this.RemoteActionCompatParcelizer = new IntStack();
        } catch (Throwable th) {
            slotReaderFlutterError2.FlutterError = true;
            slotReaderFlutterError2.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError2, slotReaderFlutterError2.WakelockPlusApiCompanionExternalSyntheticLambda1);
            throw th;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final CoroutineContext WakelockPlusApiCodec() {
        return this.IPostMessageServiceStub.getICustomTabsServiceDefault();
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void IsEnabledMessage(int p0) {
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(p0, (Object) null, GroupKind.Companion.FlutterError(), (Object) null);
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void ICustomTabsCallbackStubProxy() {
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(-127, (Object) null, GroupKind.Companion.FlutterError(), (Object) null);
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean _CREATION() {
        if (!ICustomTabsServiceDefault() || this.ITrustedWebActivityCallbackStubProxy) {
            return true;
        }
        RecomposeScopeImpl recomposeScopeImplIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel();
        return (recomposeScopeImplIEngagementSignalsCallback_Parcel == null || (recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError & 4) == 0) ? false : true;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void ColorUtils(int p0, Object p1) {
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(p0, p1, GroupKind.Companion.FlutterError(), (Object) null);
    }

    final void IEngagementSignalsCallbackDefault() {
        ICustomTabsService_Parcel();
        this.ITrustedWebActivityCallback.IsEnabledMessageCompanion.clear();
        this.IEngagementSignalsCallbackStub.ColorUtilsCompanion = 0;
        this.ICustomTabsCallback.ColorUtilsCompanion = 0;
        this._CREATION.ColorUtilsCompanion = 0;
        this.ITrustedWebActivityServiceDefault.ColorUtilsCompanion = 0;
        this.ITrustedWebActivityCallback_Parcel = null;
        if (!this.ITrustedWebActivityService.FlutterError) {
            SlotReader slotReader = this.ITrustedWebActivityService;
            slotReader.FlutterError = true;
            slotReader.WakelockPlusApiCodec.ColorUtils(slotReader, slotReader.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if (!this.INotificationSideChannelStubProxy.FlutterError) {
            this.INotificationSideChannelStubProxy.IsEnabledMessageCompanion();
        }
        FixupList fixupList = this.ICustomTabsCallback_Parcel;
        fixupList.IsEnabledMessage.IsEnabledMessageCompanion();
        fixupList.ColorUtils.IsEnabledMessageCompanion();
        ICustomTabsServiceStub();
        this.Messages_gKt = 0;
        this.ToggleMessageCompanion = 0;
        this.IPostMessageServiceDefault = false;
        this.ICustomTabsCallbackStub = false;
        this.ITrustedWebActivityServiceStub = false;
        this.IEngagementSignalsCallback = false;
        this.ICustomTabsCallbackDefault = false;
        this.ITrustedWebActivityServiceStubProxy = -1;
    }

    public final void IEngagementSignalsCallbackStubProxy() {
        this.ICustomTabsServiceStub.IsEnabledMessageCompanion.clear();
        this.IEngagementSignalsCallbackDefault.clear();
        this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessageCompanion();
        this.ITrustedWebActivityCallback_Parcel = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void ICustomTabsService() {
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(125, (Object) null, GroupKind.Companion.ColorUtilsCompanion(), (Object) null);
        this.IPostMessageServiceDefault = true;
    }

    @Override // androidx.compose.runtime.Composer
    public final void ICustomTabsServiceStubProxy() {
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(125, (Object) null, GroupKind.Companion.ColorUtils(), (Object) null);
        this.IPostMessageServiceDefault = true;
    }

    @Override // androidx.compose.runtime.Composer
    public final <T> void IsEnabledMessage(Function0<? extends T> p0) {
        int i;
        Operations operations;
        if (this.IPostMessageServiceDefault) {
            this.IPostMessageServiceDefault = false;
            if (this.ICustomTabsCallbackStub) {
                IntStack intStack = this.IEngagementSignalsCallbackStub;
                int i2 = intStack.IsEnabledMessageCompanion[intStack.ColorUtilsCompanion - 1];
                SlotWriter slotWriter = this.INotificationSideChannelStubProxy;
                Anchor anchorIsEnabledMessage = slotWriter.IsEnabledMessage(slotWriter.WakelockPlusApiCompanioncodec2);
                this.CoroutineDebuggingKt++;
                FixupList fixupList = this.ICustomTabsCallback_Parcel;
                Operations operations2 = fixupList.ColorUtils;
                Operation.InsertNodeFixup insertNodeFixup = Operation.InsertNodeFixup.INSTANCE;
                operations2.IsEnabledMessageCompanion(insertNodeFixup);
                Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations2);
                Operation.InsertNodeFixup insertNodeFixup2 = Operation.InsertNodeFixup.INSTANCE;
                Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
                Operation.InsertNodeFixup insertNodeFixup3 = Operation.InsertNodeFixup.INSTANCE;
                Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), i2);
                Operation.InsertNodeFixup insertNodeFixup4 = Operation.InsertNodeFixup.INSTANCE;
                Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(1), anchorIsEnabledMessage);
                if (operations2.ToggleMessage == Operations.ColorUtils(insertNodeFixup.getColorUtilsCompanion()) && operations2.WakelockPlusApi == Operations.ColorUtils(insertNodeFixup.getIsEnabledMessage())) {
                    Operations operations3 = fixupList.IsEnabledMessage;
                    Operation.PostInsertNodeFixup postInsertNodeFixup = Operation.PostInsertNodeFixup.INSTANCE;
                    operations3.IsEnabledMessageCompanion(postInsertNodeFixup);
                    Operations operationsColorUtilsCompanion2 = Operations.WriteScope.ColorUtilsCompanion(operations3);
                    Operation.PostInsertNodeFixup postInsertNodeFixup2 = Operation.PostInsertNodeFixup.INSTANCE;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.IntParameter.IsEnabledMessage(0), i2);
                    Operation.PostInsertNodeFixup postInsertNodeFixup3 = Operation.PostInsertNodeFixup.INSTANCE;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(0), anchorIsEnabledMessage);
                    if (operations3.ToggleMessage == Operations.ColorUtils(postInsertNodeFixup.getColorUtilsCompanion()) && operations3.WakelockPlusApi == Operations.ColorUtils(postInsertNodeFixup.getIsEnabledMessage())) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    int colorUtilsCompanion = postInsertNodeFixup.getColorUtilsCompanion();
                    int i3 = 0;
                    for (int i4 = 0; i4 < colorUtilsCompanion; i4++) {
                        if (((1 << i4) & operations3.ToggleMessage) != 0) {
                            if (i3 > 0) {
                                sb.append(", ");
                            }
                            sb.append(postInsertNodeFixup.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i4)));
                            i3++;
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    StringBuilder sb2 = new StringBuilder();
                    int isEnabledMessage = postInsertNodeFixup.getIsEnabledMessage();
                    int i5 = 0;
                    int i6 = 0;
                    while (i6 < isEnabledMessage) {
                        if (((1 << i6) & operations3.WakelockPlusApi) != 0) {
                            if (i3 > 0) {
                                sb2.append(", ");
                            }
                            operations = operations3;
                            sb2.append(postInsertNodeFixup.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i6)));
                            i5++;
                        } else {
                            operations = operations3;
                        }
                        i6++;
                        operations3 = operations;
                    }
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(postInsertNodeFixup);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i3);
                    sb3.append(" int arguments (");
                    sb3.append(string);
                    sb3.append(") and ");
                    sb3.append(i5);
                    sb3.append(" object arguments (");
                    sb3.append(string2);
                    sb3.append(").");
                    throw new IllegalStateException(sb3.toString().toString());
                }
                StringBuilder sb4 = new StringBuilder();
                int colorUtilsCompanion2 = insertNodeFixup.getColorUtilsCompanion();
                int i7 = 0;
                for (int i8 = 0; i8 < colorUtilsCompanion2; i8++) {
                    if ((operations2.ToggleMessage & (1 << i8)) != 0) {
                        if (i7 > 0) {
                            sb4.append(", ");
                        }
                        sb4.append(insertNodeFixup.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i8)));
                        i7++;
                    }
                }
                String string3 = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                StringBuilder sb5 = new StringBuilder();
                int isEnabledMessage2 = insertNodeFixup.getIsEnabledMessage();
                int i9 = 0;
                int i10 = 0;
                while (i9 < isEnabledMessage2) {
                    if (((1 << i9) & operations2.WakelockPlusApi) != 0) {
                        if (i7 > 0) {
                            sb5.append(", ");
                        }
                        i = isEnabledMessage2;
                        sb5.append(insertNodeFixup.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i9)));
                        i10++;
                    } else {
                        i = isEnabledMessage2;
                    }
                    i9++;
                    isEnabledMessage2 = i;
                }
                String string4 = sb5.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "");
                StringBuilder sb6 = new StringBuilder("Error while pushing ");
                sb6.append(insertNodeFixup);
                sb6.append(". Not all arguments were provided. Missing ");
                sb6.append(i7);
                sb6.append(" int arguments (");
                sb6.append(string3);
                sb6.append(") and ");
                sb6.append(i10);
                sb6.append(" object arguments (");
                sb6.append(string4);
                sb6.append(").");
                throw new IllegalStateException(sb6.toString().toString());
            }
            ComposerKt.IsEnabledMessage("createNode() can only be called when inserting".toString());
            throw new KotlinNothingValueException();
        }
        ComposerKt.IsEnabledMessage("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.Composer
    public final void IEngagementSignalsCallback() {
        Object obj;
        boolean z;
        if (this.IPostMessageServiceDefault) {
            this.IPostMessageServiceDefault = false;
            if (!this.ICustomTabsCallbackStub) {
                SlotReader slotReader = this.ITrustedWebActivityService;
                int i = slotReader.ToggleMessage;
                if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, i)) {
                    int[] iArr = slotReader.WakelockPlusApi;
                    if (!SlotTableKt.Messages_gKt(iArr, i)) {
                        obj = Composer.Companion.ColorUtils;
                    } else {
                        obj = slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCodec(iArr, i)];
                    }
                } else {
                    obj = null;
                }
                this.FlutterError.ToggleMessageCompanion.IsEnabledMessageCompanion.add(obj);
                if (this.ITrustedWebActivityServiceStub && ((z = obj instanceof ComposeNodeLifecycleCallback))) {
                    ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
                    composerChangeListWriter.IsEnabledMessage();
                    ChangeList changeList = composerChangeListWriter.IsEnabledMessage;
                    if (z) {
                        changeList.ColorUtils.ColorUtils(Operation.UseCurrentNode.INSTANCE);
                        return;
                    }
                    return;
                }
                return;
            }
            ComposerKt.IsEnabledMessage("useNode() called while inserting".toString());
            throw new KotlinNothingValueException();
        }
        ComposerKt.IsEnabledMessage("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.Composer
    public final void ToggleMessageCompanion() {
        ColorUtilsCompanion(true);
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final boolean IsEnabledMessageCompanion(Object p0) {
        if (Intrinsics.areEqual(IPostMessageService_Parcel(), p0)) {
            return false;
        }
        WakelockPlusApiCompanion(p0);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final boolean IsEnabledMessage(Object p0) {
        if (IPostMessageService_Parcel() == p0) {
            return false;
        }
        WakelockPlusApiCompanion(p0);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final boolean FlutterError(boolean p0) {
        Object objIPostMessageService_Parcel = IPostMessageService_Parcel();
        if ((objIPostMessageService_Parcel instanceof Boolean) && p0 == ((Boolean) objIPostMessageService_Parcel).booleanValue()) {
            return false;
        }
        WakelockPlusApiCompanion(Boolean.valueOf(p0));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final boolean FlutterError(float p0) {
        Object objIPostMessageService_Parcel = IPostMessageService_Parcel();
        if ((objIPostMessageService_Parcel instanceof Float) && p0 == ((Number) objIPostMessageService_Parcel).floatValue()) {
            return false;
        }
        WakelockPlusApiCompanion(Float.valueOf(p0));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final boolean IsEnabledMessageCompanion(long p0) {
        Object objIPostMessageService_Parcel = IPostMessageService_Parcel();
        if ((objIPostMessageService_Parcel instanceof Long) && p0 == ((Number) objIPostMessageService_Parcel).longValue()) {
            return false;
        }
        WakelockPlusApiCompanion(Long.valueOf(p0));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final boolean IsEnabledMessageCompanion(int p0) {
        Object objIPostMessageService_Parcel = IPostMessageService_Parcel();
        if ((objIPostMessageService_Parcel instanceof Integer) && p0 == ((Number) objIPostMessageService_Parcel).intValue()) {
            return false;
        }
        WakelockPlusApiCompanion(Integer.valueOf(p0));
        return true;
    }

    private void ColorUtilsCompanion(Object p0) {
        if (p0 instanceof RememberObserver) {
            if (this.ICustomTabsCallbackStub) {
                Operations operations = this.FlutterError.IsEnabledMessage.ColorUtils;
                Operation.Remember remember = Operation.Remember.INSTANCE;
                operations.IsEnabledMessageCompanion(remember);
                Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
                Operation.Remember remember2 = Operation.Remember.INSTANCE;
                Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), (RememberObserver) p0);
                if (operations.ToggleMessage != Operations.ColorUtils(remember.getColorUtilsCompanion()) || operations.WakelockPlusApi != Operations.ColorUtils(remember.getIsEnabledMessage())) {
                    StringBuilder sb = new StringBuilder();
                    int colorUtilsCompanion = remember.getColorUtilsCompanion();
                    int i = 0;
                    for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
                        if (((1 << i2) & operations.ToggleMessage) != 0) {
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(remember.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                            i++;
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    StringBuilder sb2 = new StringBuilder();
                    int isEnabledMessage = remember.getIsEnabledMessage();
                    int i3 = 0;
                    for (int i4 = 0; i4 < isEnabledMessage; i4++) {
                        if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                            if (i > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(remember.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                            i3++;
                        }
                    }
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(remember);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i);
                    sb3.append(" int arguments (");
                    sb3.append(string);
                    sb3.append(") and ");
                    sb3.append(i3);
                    sb3.append(" object arguments (");
                    sb3.append(string2);
                    sb3.append(").");
                    throw new IllegalStateException(sb3.toString().toString());
                }
            }
            this.ColorUtils.add(p0);
            p0 = new RememberObserverHolder((RememberObserver) p0);
        }
        WakelockPlusApiCompanion(p0);
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionData WakelockPlusApiCompanioncodec2() {
        return this.INotificationSideChannelDefault;
    }

    @Override // androidx.compose.runtime.Composer
    public final void ColorUtilsCompanion(Function0<Unit> p0) {
        Operations operations = this.FlutterError.IsEnabledMessage.ColorUtils;
        Operation.SideEffect sideEffect = Operation.SideEffect.INSTANCE;
        operations.IsEnabledMessageCompanion(sideEffect);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.SideEffect sideEffect2 = Operation.SideEffect.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
        if (operations.ToggleMessage == Operations.ColorUtils(sideEffect.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(sideEffect.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = sideEffect.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(sideEffect.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = sideEffect.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(sideEffect.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(sideEffect);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionLocalMap CoroutineDebuggingKt() {
        PersistentCompositionLocalMap persistentCompositionLocalMapColorUtils = this.IPostMessageService_Parcel;
        if (persistentCompositionLocalMapColorUtils == null) {
            persistentCompositionLocalMapColorUtils = ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
        }
        return persistentCompositionLocalMapColorUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.runtime.Composer
    public final void FlutterError(ProvidedValue<?> p0) {
        Object obj;
        PersistentCompositionLocalMap persistentCompositionLocalMapFlutterError;
        PersistentCompositionLocalMap persistentCompositionLocalMap = this.IPostMessageService_Parcel;
        PersistentCompositionLocalMap persistentCompositionLocalMapColorUtils = persistentCompositionLocalMap;
        if (persistentCompositionLocalMap == null) {
            persistentCompositionLocalMapColorUtils = ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
        }
        Object obj2 = ComposerKt.IsEnabledMessage;
        GroupKind.Companion companion = GroupKind.INSTANCE;
        State<? extends Object> state = null;
        IsEnabledMessageCompanion(201, obj2, GroupKind.Companion.FlutterError(), (Object) null);
        Object objICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
        if (!Intrinsics.areEqual(objICustomTabsCallback_Parcel, Composer.Companion.ColorUtils)) {
            Intrinsics.checkNotNull(objICustomTabsCallback_Parcel, "");
            state = (State) objICustomTabsCallback_Parcel;
        }
        CompositionLocal<Object> compositionLocalIsEnabledMessage = p0.IsEnabledMessage();
        Intrinsics.checkNotNull(compositionLocalIsEnabledMessage, "");
        State<Object> stateIsEnabledMessageCompanion = compositionLocalIsEnabledMessage.IsEnabledMessageCompanion(p0.ColorUtils(), state);
        boolean z = true;
        boolean z2 = !Intrinsics.areEqual(stateIsEnabledMessageCompanion, state);
        if (z2) {
            ColorUtilsCompanion(stateIsEnabledMessageCompanion);
        }
        if (this.ICustomTabsCallbackStub) {
            persistentCompositionLocalMapFlutterError = persistentCompositionLocalMapColorUtils.FlutterError(compositionLocalIsEnabledMessage, stateIsEnabledMessageCompanion);
            this.INotificationSideChannel_Parcel = true;
        } else {
            SlotReader slotReader = this.ITrustedWebActivityService;
            int i = slotReader.ColorUtils;
            int[] iArr = slotReader.WakelockPlusApi;
            if (!SlotTableKt.ToggleMessage(iArr, i)) {
                obj = Composer.Companion.ColorUtils;
            } else {
                obj = slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.FlutterError(iArr, i)];
            }
            Intrinsics.checkNotNull(obj, "");
            PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) obj;
            persistentCompositionLocalMapFlutterError = ((!ICustomTabsServiceDefault() || z2) && (p0.getIsEnabledMessageCompanion() || !CompositionLocalMapKt.FlutterError(persistentCompositionLocalMapColorUtils, compositionLocalIsEnabledMessage))) ? persistentCompositionLocalMapColorUtils.FlutterError(compositionLocalIsEnabledMessage, stateIsEnabledMessageCompanion) : persistentCompositionLocalMap2;
            if (!this.ITrustedWebActivityServiceStub && persistentCompositionLocalMap2 == persistentCompositionLocalMapFlutterError) {
            }
            if (z && !this.ICustomTabsCallbackStub) {
                ColorUtilsCompanion(persistentCompositionLocalMapFlutterError);
            }
            this.ITrustedWebActivityServiceDefault.FlutterError(this.ITrustedWebActivityCallbackStubProxy ? 1 : 0);
            this.ITrustedWebActivityCallbackStubProxy = z;
            this.IPostMessageService_Parcel = persistentCompositionLocalMapFlutterError;
            Object obj3 = ComposerKt.IsEnabledMessageCompanion;
            GroupKind.Companion companion2 = GroupKind.INSTANCE;
            IsEnabledMessageCompanion(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER, obj3, GroupKind.Companion.FlutterError(), persistentCompositionLocalMapFlutterError);
        }
        z = false;
        if (z) {
            ColorUtilsCompanion(persistentCompositionLocalMapFlutterError);
        }
        this.ITrustedWebActivityServiceDefault.FlutterError(this.ITrustedWebActivityCallbackStubProxy ? 1 : 0);
        this.ITrustedWebActivityCallbackStubProxy = z;
        this.IPostMessageService_Parcel = persistentCompositionLocalMapFlutterError;
        Object obj32 = ComposerKt.IsEnabledMessageCompanion;
        GroupKind.Companion companion22 = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER, obj32, GroupKind.Companion.FlutterError(), persistentCompositionLocalMapFlutterError);
    }

    private final void ColorUtilsCompanion(PersistentCompositionLocalMap p0) {
        IntMap<PersistentCompositionLocalMap> intMap = this.ITrustedWebActivityCallback_Parcel;
        if (intMap == null) {
            intMap = new IntMap<>(0, 1, null);
            this.ITrustedWebActivityCallback_Parcel = intMap;
        }
        intMap.ColorUtils.put(this.ITrustedWebActivityService.ColorUtils, p0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.runtime.Composer
    public final void FlutterError(ProvidedValue<?>[] p0) {
        PersistentCompositionLocalMap persistentCompositionLocalMapIsEnabledMessageCompanion;
        PersistentCompositionLocalMap persistentCompositionLocalMapColorUtils = this.IPostMessageService_Parcel;
        if (persistentCompositionLocalMapColorUtils == null) {
            persistentCompositionLocalMapColorUtils = ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
        }
        Object obj = ComposerKt.IsEnabledMessage;
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(201, obj, GroupKind.Companion.FlutterError(), (Object) null);
        boolean z = false;
        if (this.ICustomTabsCallbackStub) {
            persistentCompositionLocalMapIsEnabledMessageCompanion = IsEnabledMessageCompanion(persistentCompositionLocalMapColorUtils, CompositionLocalMapKt.IsEnabledMessageCompanion(p0, persistentCompositionLocalMapColorUtils, PersistentCompositionLocalMapKt.ColorUtilsCompanion()));
            this.INotificationSideChannel_Parcel = true;
        } else {
            SlotReader slotReader = this.ITrustedWebActivityService;
            Object objColorUtils = slotReader.ColorUtils(slotReader.ColorUtils, 0);
            Intrinsics.checkNotNull(objColorUtils, "");
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) objColorUtils;
            SlotReader slotReader2 = this.ITrustedWebActivityService;
            Object objColorUtils2 = slotReader2.ColorUtils(slotReader2.ColorUtils, 1);
            Intrinsics.checkNotNull(objColorUtils2, "");
            PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) objColorUtils2;
            PersistentCompositionLocalMap persistentCompositionLocalMapIsEnabledMessageCompanion2 = CompositionLocalMapKt.IsEnabledMessageCompanion(p0, persistentCompositionLocalMapColorUtils, persistentCompositionLocalMap2);
            if (!ICustomTabsServiceDefault() || this.ITrustedWebActivityServiceStub || !Intrinsics.areEqual(persistentCompositionLocalMap2, persistentCompositionLocalMapIsEnabledMessageCompanion2)) {
                persistentCompositionLocalMapIsEnabledMessageCompanion = IsEnabledMessageCompanion(persistentCompositionLocalMapColorUtils, persistentCompositionLocalMapIsEnabledMessageCompanion2);
                if (this.ITrustedWebActivityServiceStub || !Intrinsics.areEqual(persistentCompositionLocalMapIsEnabledMessageCompanion, persistentCompositionLocalMap)) {
                    z = true;
                }
            } else {
                this.CoroutineDebuggingKt += this.ITrustedWebActivityService.ToggleMessage();
                persistentCompositionLocalMapIsEnabledMessageCompanion = persistentCompositionLocalMap;
            }
        }
        if (z && !this.ICustomTabsCallbackStub) {
            ColorUtilsCompanion(persistentCompositionLocalMapIsEnabledMessageCompanion);
        }
        this.ITrustedWebActivityServiceDefault.FlutterError(this.ITrustedWebActivityCallbackStubProxy ? 1 : 0);
        this.ITrustedWebActivityCallbackStubProxy = z;
        this.IPostMessageService_Parcel = persistentCompositionLocalMapIsEnabledMessageCompanion;
        Object obj2 = ComposerKt.IsEnabledMessageCompanion;
        GroupKind.Companion companion2 = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER, obj2, GroupKind.Companion.FlutterError(), persistentCompositionLocalMapIsEnabledMessageCompanion);
    }

    @Override // androidx.compose.runtime.Composer
    public final <T> T IsEnabledMessage(CompositionLocal<T> p0) {
        PersistentCompositionLocalMap persistentCompositionLocalMapColorUtils = this.IPostMessageService_Parcel;
        if (persistentCompositionLocalMapColorUtils == null) {
            persistentCompositionLocalMapColorUtils = ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
        }
        return (T) CompositionLocalMapKt.ColorUtilsCompanion(persistentCompositionLocalMapColorUtils, p0);
    }

    private final void IsEnabledMessage(boolean p0, Object p1) {
        if (p0) {
            this.ITrustedWebActivityService.WakelockPlusApiCompanion();
            return;
        }
        if (p1 != null && this.ITrustedWebActivityService.ColorUtilsCompanion() != p1) {
            ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
            composerChangeListWriter.FlutterError(false);
            composerChangeListWriter.IsEnabledMessage.IsEnabledMessageCompanion(p1);
        }
        this.ITrustedWebActivityService.WakelockPlusApi();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(int r15, java.lang.Object r16, int r17, java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.IsEnabledMessageCompanion(int, java.lang.Object, int, java.lang.Object):void");
    }

    private final void ColorUtilsCompanion(boolean p0, Pending p1) {
        Stack<Pending> stack = this.ITrustedWebActivityCallback;
        stack.IsEnabledMessageCompanion.add(this.ITrustedWebActivityCallbackDefault);
        this.ITrustedWebActivityCallbackDefault = p1;
        this.IEngagementSignalsCallbackStub.FlutterError(this.IEngagementSignalsCallbackStubProxy);
        if (p0) {
            this.IEngagementSignalsCallbackStubProxy = 0;
        }
        this.ICustomTabsCallback.FlutterError(this.CoroutineDebuggingKt);
        this.CoroutineDebuggingKt = 0;
    }

    private final void IsEnabledMessageCompanion(int p0, int p1) {
        int iColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (iColorUtilsCompanion != p1) {
            int size = this.ITrustedWebActivityCallback.IsEnabledMessageCompanion.size() - 1;
            while (p0 != -1) {
                int iColorUtilsCompanion2 = ColorUtilsCompanion(p0) + (p1 - iColorUtilsCompanion);
                IsEnabledMessage(p0, iColorUtilsCompanion2);
                int i = size;
                while (true) {
                    if (i >= 0) {
                        Pending pending = this.ITrustedWebActivityCallback.IsEnabledMessageCompanion.get(i);
                        if (pending != null && pending.ColorUtilsCompanion(p0, iColorUtilsCompanion2)) {
                            size = i - 1;
                            break;
                        }
                        i--;
                    } else {
                        break;
                    }
                }
                if (p0 < 0) {
                    p0 = this.ITrustedWebActivityService.ToggleMessage;
                } else if (SlotTableKt.Messages_gKt(this.ITrustedWebActivityService.WakelockPlusApi, p0)) {
                    return;
                } else {
                    p0 = SlotTableKt.ArtificialStackFrames(this.ITrustedWebActivityService.WakelockPlusApi, p0);
                }
            }
        }
    }

    private final int FlutterError(int p0, int p1, int p2, int p3) {
        int iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(this.ITrustedWebActivityService.WakelockPlusApi, p1);
        while (iArtificialStackFrames != p2 && !SlotTableKt.Messages_gKt(this.ITrustedWebActivityService.WakelockPlusApi, iArtificialStackFrames)) {
            iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(this.ITrustedWebActivityService.WakelockPlusApi, iArtificialStackFrames);
        }
        if (SlotTableKt.Messages_gKt(this.ITrustedWebActivityService.WakelockPlusApi, iArtificialStackFrames)) {
            p3 = 0;
        }
        if (iArtificialStackFrames == p1) {
            return p3;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(iArtificialStackFrames);
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityService.WakelockPlusApi, p1);
        int iColorUtilsCompanion2 = p3;
        loop1: while (iColorUtilsCompanion2 < (iColorUtilsCompanion - iWakelockPlusApiCompanionExternalSyntheticLambda0) + p3 && iArtificialStackFrames != p0) {
            iArtificialStackFrames++;
            while (iArtificialStackFrames < p0) {
                int iWakelockPlusApi = SlotTableKt.WakelockPlusApi(this.ITrustedWebActivityService.WakelockPlusApi, iArtificialStackFrames) + iArtificialStackFrames;
                if (p0 >= iWakelockPlusApi) {
                    iColorUtilsCompanion2 += ColorUtilsCompanion(iArtificialStackFrames);
                    iArtificialStackFrames = iWakelockPlusApi;
                }
            }
        }
        return iColorUtilsCompanion2;
    }

    final void IsEnabledMessage(int p0, int p1) {
        if (ColorUtilsCompanion(p0) != p1) {
            if (p0 < 0) {
                MutableIntIntMap mutableIntIntMap = this.IPostMessageService;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap(0, 1, null);
                    this.IPostMessageService = mutableIntIntMap;
                }
                mutableIntIntMap.IsEnabledMessage(p0, p1);
                return;
            }
            int[] iArr = this.IEngagementSignalsCallback_Parcel;
            if (iArr == null) {
                iArr = new int[this.ITrustedWebActivityService.ToggleMessageCompanion];
                ArraysKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
                this.IEngagementSignalsCallback_Parcel = iArr;
            }
            iArr[p0] = p1;
        }
    }

    private final void ColorUtils(int p0, int p1) {
        Object obj;
        if (p0 <= 0 || p0 == p1) {
            return;
        }
        ColorUtils(SlotTableKt.ArtificialStackFrames(this.ITrustedWebActivityService.WakelockPlusApi, p0), p1);
        if (SlotTableKt.Messages_gKt(this.ITrustedWebActivityService.WakelockPlusApi, p0)) {
            ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
            SlotReader slotReader = this.ITrustedWebActivityService;
            if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, p0)) {
                int[] iArr = slotReader.WakelockPlusApi;
                if (!SlotTableKt.Messages_gKt(iArr, p0)) {
                    obj = Composer.Companion.ColorUtils;
                } else {
                    obj = slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCodec(iArr, p0)];
                }
            } else {
                obj = null;
            }
            composerChangeListWriter.ToggleMessageCompanion.IsEnabledMessageCompanion.add(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int ColorUtils(int r6, int r7, int r8) {
        /*
            r5 = this;
            if (r6 == r7) goto L83
            r0 = r5
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            androidx.compose.runtime.SlotReader r0 = r5.ITrustedWebActivityService
            int[] r1 = r0.WakelockPlusApi
            boolean r1 = androidx.compose.runtime.SlotTableKt.ToggleMessageCompanion(r1, r6)
            r2 = 126665345(0x78cc281, float:2.1179178E-34)
            if (r1 == 0) goto L3e
            int[] r1 = r0.WakelockPlusApi
            boolean r3 = androidx.compose.runtime.SlotTableKt.ToggleMessageCompanion(r1, r6)
            if (r3 == 0) goto L23
            java.lang.Object[] r0 = r0.WakelockPlusApiCompanioncodec2
            int r1 = androidx.compose.runtime.SlotTableKt.WakelockPlusApiCompanioncodec2(r1, r6)
            r0 = r0[r1]
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 == 0) goto L3c
            boolean r1 = r0 instanceof java.lang.Enum
            if (r1 == 0) goto L31
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r0 = r0.ordinal()
            goto L6c
        L31:
            boolean r1 = r0 instanceof androidx.compose.runtime.MovableContent
            if (r1 == 0) goto L37
            r0 = r2
            goto L6c
        L37:
            int r0 = r0.hashCode()
            goto L6c
        L3c:
            r0 = 0
            goto L6c
        L3e:
            int[] r1 = r0.WakelockPlusApi
            int r1 = androidx.compose.runtime.SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(r1, r6)
            r3 = 207(0xcf, float:2.9E-43)
            if (r1 != r3) goto L6b
            int[] r3 = r0.WakelockPlusApi
            boolean r4 = androidx.compose.runtime.SlotTableKt.ToggleMessage(r3, r6)
            if (r4 == 0) goto L59
            java.lang.Object[] r0 = r0.WakelockPlusApiCompanioncodec2
            int r3 = androidx.compose.runtime.SlotTableKt.FlutterError(r3, r6)
            r0 = r0[r3]
            goto L5b
        L59:
            java.lang.Object r0 = androidx.compose.runtime.Composer.Companion.ColorUtils
        L5b:
            if (r0 == 0) goto L6b
            java.lang.Object r3 = androidx.compose.runtime.Composer.Companion.ColorUtils
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L66
            goto L6b
        L66:
            int r0 = r0.hashCode()
            goto L6c
        L6b:
            r0 = r1
        L6c:
            if (r0 != r2) goto L70
            r8 = r0
            goto L83
        L70:
            androidx.compose.runtime.SlotReader r1 = r5.ITrustedWebActivityService
            int[] r1 = r1.WakelockPlusApi
            int r6 = androidx.compose.runtime.SlotTableKt.ArtificialStackFrames(r1, r6)
            int r6 = r5.ColorUtils(r6, r7, r8)
            r7 = 3
            int r6 = java.lang.Integer.rotateLeft(r6, r7)
            r8 = r6 ^ r0
        L83:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.ColorUtils(int, int, int):int");
    }

    private final void IPostMessageServiceStub() {
        SlotReader slotReader = this.ITrustedWebActivityService;
        int i = slotReader.ToggleMessage;
        this.CoroutineDebuggingKt = i >= 0 ? SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(slotReader.WakelockPlusApi, i) : 0;
        this.ITrustedWebActivityService.Messages_gKt();
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void ICustomTabsCallbackStub() {
        if (this.CoroutineDebuggingKt == 0) {
            RecomposeScopeImpl recomposeScopeImplIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel();
            if (recomposeScopeImplIEngagementSignalsCallback_Parcel != null) {
                recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError |= 16;
            }
            if (this.IEngagementSignalsCallbackDefault.isEmpty()) {
                IPostMessageServiceStub();
                return;
            } else {
                ITrustedWebActivityCallback();
                return;
            }
        }
        ComposerKt.IsEnabledMessage("No nodes can be emitted before calling skipAndEndGroup".toString());
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.Composer FlutterError(int r4) {
        /*
            r3 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.INSTANCE
            int r0 = androidx.compose.runtime.GroupKind.Companion.FlutterError()
            r1 = 0
            r3.IsEnabledMessageCompanion(r4, r1, r0, r1)
            boolean r4 = r3.ICustomTabsCallbackStub
            java.lang.String r0 = ""
            if (r4 == 0) goto L36
            androidx.compose.runtime.ControlledComposition r4 = r3.getWakelockPlusApiCompanion()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            androidx.compose.runtime.RecomposeScopeImpl r0 = new androidx.compose.runtime.RecomposeScopeImpl
            androidx.compose.runtime.CompositionImpl r4 = (androidx.compose.runtime.CompositionImpl) r4
            androidx.compose.runtime.RecomposeScopeOwner r4 = (androidx.compose.runtime.RecomposeScopeOwner) r4
            r0.<init>(r4)
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r4 = r3.ICustomTabsServiceStub
            java.util.ArrayList<T> r4 = r4.IsEnabledMessageCompanion
            r4.add(r0)
            r3.WakelockPlusApiCompanion(r0)
            int r4 = r3.ToggleMessage
            r0.IsEnabledMessageCompanion = r4
            int r4 = r0.FlutterError
            r4 = r4 & (-17)
            r0.FlutterError = r4
            goto La4
        L36:
            java.util.List<androidx.compose.runtime.Invalidation> r4 = r3.IEngagementSignalsCallbackDefault
            androidx.compose.runtime.SlotReader r2 = r3.ITrustedWebActivityService
            int r2 = r2.ToggleMessage
            int r2 = androidx.compose.runtime.ComposerKt.IsEnabledMessage(r4, r2)
            if (r2 < 0) goto L49
            java.lang.Object r4 = r4.remove(r2)
            r1 = r4
            androidx.compose.runtime.Invalidation r1 = (androidx.compose.runtime.Invalidation) r1
        L49:
            androidx.compose.runtime.SlotReader r4 = r3.ITrustedWebActivityService
            java.lang.Object r4 = r4.IsEnabledMessageCompanion()
            java.lang.Object r2 = androidx.compose.runtime.Composer.Companion.ColorUtils
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto L6b
            androidx.compose.runtime.ControlledComposition r4 = r3.getWakelockPlusApiCompanion()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            androidx.compose.runtime.RecomposeScopeImpl r0 = new androidx.compose.runtime.RecomposeScopeImpl
            androidx.compose.runtime.CompositionImpl r4 = (androidx.compose.runtime.CompositionImpl) r4
            androidx.compose.runtime.RecomposeScopeOwner r4 = (androidx.compose.runtime.RecomposeScopeOwner) r4
            r0.<init>(r4)
            r3.WakelockPlusApiCompanion(r0)
            goto L71
        L6b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            r0 = r4
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
        L71:
            if (r1 != 0) goto L8e
            int r4 = r0.FlutterError
            r4 = r4 & 64
            if (r4 == 0) goto L7b
            r4 = 1
            goto L7c
        L7b:
            r4 = 0
        L7c:
            if (r4 == 0) goto L84
            int r1 = r0.FlutterError
            r1 = r1 & (-65)
            r0.FlutterError = r1
        L84:
            if (r4 == 0) goto L87
            goto L8e
        L87:
            int r4 = r0.FlutterError
            r4 = r4 & (-9)
        L8b:
            r0.FlutterError = r4
            goto L93
        L8e:
            int r4 = r0.FlutterError
            r4 = r4 | 8
            goto L8b
        L93:
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r4 = r3.ICustomTabsServiceStub
            java.util.ArrayList<T> r4 = r4.IsEnabledMessageCompanion
            r4.add(r0)
            int r4 = r3.ToggleMessage
            r0.IsEnabledMessageCompanion = r4
            int r4 = r0.FlutterError
            r4 = r4 & (-17)
            r0.FlutterError = r4
        La4:
            r4 = r3
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.FlutterError(int):androidx.compose.runtime.Composer");
    }

    @Override // androidx.compose.runtime.Composer
    public final void ColorUtils(MovableContent<?> p0, Object p1) {
        Intrinsics.checkNotNull(p0, "");
        PersistentCompositionLocalMap persistentCompositionLocalMapColorUtils = this.IPostMessageService_Parcel;
        if (persistentCompositionLocalMapColorUtils == null) {
            persistentCompositionLocalMapColorUtils = ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
        }
        IsEnabledMessage(p0, persistentCompositionLocalMapColorUtils, p1, false);
    }

    public final boolean IsEnabledMessage(IdentityArrayMap<RecomposeScopeImpl, IdentityArraySet<Object>> p0) {
        if (this.IsEnabledMessageCompanion.ColorUtils.Messages_gKt != 0) {
            ComposerKt.IsEnabledMessage("Expected applyChanges() to have been called".toString());
            throw new KotlinNothingValueException();
        }
        if (p0.IsEnabledMessageCompanion <= 0 && !(!this.IEngagementSignalsCallbackDefault.isEmpty()) && !this.ICustomTabsCallbackDefault) {
            return false;
        }
        IsEnabledMessage(p0, (Function2<? super Composer, ? super Integer, Unit>) null);
        return this.IsEnabledMessageCompanion.ColorUtils.Messages_gKt != 0;
    }

    private static final int IsEnabledMessageCompanion(ComposerImpl composerImpl, int i, boolean z, int i2) {
        Object obj;
        SlotReader slotReader = composerImpl.ITrustedWebActivityService;
        if (SlotTableKt.WakelockPlusApiCompanion(slotReader.WakelockPlusApi, i)) {
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(slotReader.WakelockPlusApi, i);
            int[] iArr = slotReader.WakelockPlusApi;
            Object obj2 = SlotTableKt.ToggleMessageCompanion(iArr, i) ? slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCompanioncodec2(iArr, i)] : null;
            if (iWakelockPlusApiCompanionExternalSyntheticLambda1 == 126665345 && (obj2 instanceof MovableContent)) {
                MovableContent movableContent = (MovableContent) obj2;
                Object objColorUtils = slotReader.ColorUtils(i, 0);
                Anchor anchorIsEnabledMessage = slotReader.IsEnabledMessage(i);
                List<Invalidation> listColorUtils = ComposerKt.ColorUtils(composerImpl.IEngagementSignalsCallbackDefault, i, SlotTableKt.WakelockPlusApi(slotReader.WakelockPlusApi, i) + i);
                ArrayList arrayList = new ArrayList(listColorUtils.size());
                int size = listColorUtils.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Invalidation invalidation = listColorUtils.get(i3);
                    arrayList.add(TuplesKt.to(invalidation.getColorUtils(), invalidation.IsEnabledMessageCompanion));
                }
                MovableContentStateReference movableContentStateReference = new MovableContentStateReference(movableContent, objColorUtils, composerImpl.getWakelockPlusApiCompanion(), composerImpl.INotificationSideChannelDefault, anchorIsEnabledMessage, arrayList, composerImpl.ColorUtils(i));
                composerImpl.IPostMessageServiceStub.IsEnabledMessage(movableContentStateReference);
                composerImpl.FlutterError.ColorUtilsCompanion();
                composerImpl.FlutterError.IsEnabledMessage.ColorUtilsCompanion(composerImpl.getWakelockPlusApiCompanion(), composerImpl.IPostMessageServiceStub, movableContentStateReference);
                if (z) {
                    composerImpl.FlutterError.IsEnabledMessageCompanion(i2, i);
                    return 0;
                }
                return SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(slotReader.WakelockPlusApi, i);
            }
            if (iWakelockPlusApiCompanionExternalSyntheticLambda1 == 206 && Intrinsics.areEqual(obj2, ComposerKt.WakelockPlusApiCompanion)) {
                Object objColorUtils2 = slotReader.ColorUtils(i, 0);
                CompositionContextHolder compositionContextHolder = objColorUtils2 instanceof CompositionContextHolder ? (CompositionContextHolder) objColorUtils2 : null;
                if (compositionContextHolder != null) {
                    for (ComposerImpl composerImpl2 : compositionContextHolder.getIsEnabledMessage().ColorUtils()) {
                        composerImpl2.ITrustedWebActivityCallbackDefault();
                        composerImpl.IPostMessageServiceStub.IsEnabledMessage(composerImpl2.getWakelockPlusApiCompanion());
                    }
                }
                return SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(slotReader.WakelockPlusApi, i);
            }
            if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, i)) {
                return 1;
            }
            return SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(slotReader.WakelockPlusApi, i);
        }
        if (!SlotTableKt.ColorUtils(slotReader.WakelockPlusApi, i)) {
            if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, i)) {
                return 1;
            }
            return SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(slotReader.WakelockPlusApi, i);
        }
        int iWakelockPlusApi = SlotTableKt.WakelockPlusApi(slotReader.WakelockPlusApi, i);
        int iIsEnabledMessageCompanion = 0;
        for (int iWakelockPlusApi2 = i + 1; iWakelockPlusApi2 < iWakelockPlusApi + i; iWakelockPlusApi2 += SlotTableKt.WakelockPlusApi(slotReader.WakelockPlusApi, iWakelockPlusApi2)) {
            boolean zMessages_gKt = SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, iWakelockPlusApi2);
            if (zMessages_gKt) {
                composerImpl.FlutterError.IsEnabledMessageCompanion();
                ComposerChangeListWriter composerChangeListWriter = composerImpl.FlutterError;
                if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, iWakelockPlusApi2)) {
                    int[] iArr2 = slotReader.WakelockPlusApi;
                    if (!SlotTableKt.Messages_gKt(iArr2, iWakelockPlusApi2)) {
                        obj = Composer.Companion.ColorUtils;
                    } else {
                        obj = slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCodec(iArr2, iWakelockPlusApi2)];
                    }
                } else {
                    obj = null;
                }
                composerChangeListWriter.ToggleMessageCompanion.IsEnabledMessageCompanion.add(obj);
            }
            iIsEnabledMessageCompanion += IsEnabledMessageCompanion(composerImpl, iWakelockPlusApi2, zMessages_gKt || z, zMessages_gKt ? 0 : i2 + iIsEnabledMessageCompanion);
            if (zMessages_gKt) {
                composerImpl.FlutterError.IsEnabledMessageCompanion();
                composerImpl.FlutterError.ColorUtils();
            }
        }
        if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, i)) {
            return 1;
        }
        return iIsEnabledMessageCompanion;
    }

    private final void ITrustedWebActivityCallbackDefault() {
        SlotTable slotTable = this.INotificationSideChannelDefault;
        if (slotTable.IsEnabledMessageCompanion <= 0 || !SlotTableKt.ColorUtils(slotTable.IsEnabledMessage, 0)) {
            return;
        }
        ChangeList changeList = new ChangeList();
        this.WakelockPlusApiCodec = changeList;
        SlotReader slotReaderFlutterError = this.INotificationSideChannelDefault.FlutterError();
        try {
            this.ITrustedWebActivityService = slotReaderFlutterError;
            ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
            ChangeList changeList2 = composerChangeListWriter.IsEnabledMessage;
            try {
                composerChangeListWriter.IsEnabledMessage = changeList;
                IsEnabledMessageCompanion(this, 0, false, 0);
                this.FlutterError.IsEnabledMessageCompanion();
                ComposerChangeListWriter composerChangeListWriter2 = this.FlutterError;
                composerChangeListWriter2.IsEnabledMessage();
                if (composerChangeListWriter2.WakelockPlusApiCompanion) {
                    composerChangeListWriter2.IsEnabledMessage.ColorUtils.ColorUtils(Operation.SkipToEndOfCurrentGroup.INSTANCE);
                    composerChangeListWriter2.FlutterError();
                }
                composerChangeListWriter.IsEnabledMessage = changeList2;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                composerChangeListWriter.IsEnabledMessage = changeList2;
                throw th;
            }
        } finally {
            slotReaderFlutterError.FlutterError = true;
            slotReaderFlutterError.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError, slotReaderFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    final void ICustomTabsService_Parcel() {
        this.ITrustedWebActivityCallbackDefault = null;
        this.IEngagementSignalsCallbackStubProxy = 0;
        this.CoroutineDebuggingKt = 0;
        this.Messages_gKt = 0;
        this.IPostMessageServiceDefault = false;
        ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
        composerChangeListWriter.WakelockPlusApiCompanion = false;
        composerChangeListWriter.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion = 0;
        composerChangeListWriter.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ICustomTabsServiceStub.IsEnabledMessageCompanion.clear();
        this.IEngagementSignalsCallback_Parcel = null;
        this.IPostMessageService = null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00038\u0007¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextHolder;", "Landroidx/compose/runtime/ReusableRememberObserver;", "Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/ComposerImpl;", "p0", "<init>", "(Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "ColorUtils", "()Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class CompositionContextHolder implements ReusableRememberObserver {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final CompositionContextImpl IsEnabledMessage;

        @Override // androidx.compose.runtime.RememberObserver
        public final void IsEnabledMessage() {
        }

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.IsEnabledMessage = compositionContextImpl;
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void ColorUtilsCompanion() {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void IsEnabledMessageCompanion() {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final CompositionContextImpl getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000b2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u001cH\u0010¢\u0006\u0004\b\u0019\u0010\u001dJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0003\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u000f\u0010\u001eJ\u001d\u0010\u0019\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0010¢\u0006\u0004\b\u0019\u0010!J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\"H\u0010¢\u0006\u0004\b\u0012\u0010#J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0012\u0010\u001bJ\u000f\u0010$\u001a\u00020\rH\u0010¢\u0006\u0004\b$\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\"H\u0010¢\u0006\u0004\b\u001a\u0010#J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000f\u0010\u001bR\u001a\u0010\u0019\u001a\u00020\u00048\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b\u0019\u0010&R\u001a\u0010\u000f\u001a\u00020\u00048\u0011X\u0091\u0004¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b\u0012\u0010&R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020'0\u001f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b\u001a\u0010)R+\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00168C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0018\"\u0004\b\u0015\u0010-R\u001a\u0010\u0012\u001a\u00020\u00028\u0011X\u0091\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0014\u00102\u001a\u0002018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R$\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0018\u00010\u001f8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u001c\u0010*\u001a\u0004\u0018\u00010\u00078\u0011X\u0091\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b*\u00106R\u0014\u00104\u001a\u0002018QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b4\u00103"}, d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/CompositionContext;", "", "p0", "", "p1", "p2", "Landroidx/compose/runtime/CompositionObserverHolder;", "p3", "<init>", "(Landroidx/compose/runtime/ComposerImpl;IZZLandroidx/compose/runtime/CompositionObserverHolder;)V", "Landroidx/compose/runtime/ControlledComposition;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/MovableContentStateReference;", "IsEnabledMessage", "(Landroidx/compose/runtime/MovableContentStateReference;)V", "()V", "ColorUtilsCompanion", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "WakelockPlusApi", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "FlutterError", "ColorUtils", "(Landroidx/compose/runtime/ControlledComposition;)V", "Landroidx/compose/runtime/MovableContentState;", "(Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentState;)V", "(Landroidx/compose/runtime/MovableContentStateReference;)Landroidx/compose/runtime/MovableContentState;", "", "Landroidx/compose/runtime/tooling/CompositionData;", "(Ljava/util/Set;)V", "Landroidx/compose/runtime/Composer;", "(Landroidx/compose/runtime/Composer;)V", "ArtificialStackFrames", "Z", "()Z", "Landroidx/compose/runtime/ComposerImpl;", "Ljava/util/Set;", "()Ljava/util/Set;", "ToggleMessage", "Landroidx/compose/runtime/MutableState;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "ToggleMessageCompanion", "I", "()I", "Lkotlin/coroutines/CoroutineContext;", "Messages_gKt", "()Lkotlin/coroutines/CoroutineContext;", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/CompositionObserverHolder;", "()Landroidx/compose/runtime/CompositionObserverHolder;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class CompositionContextImpl extends CompositionContext {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final boolean IsEnabledMessageCompanion;
        private final boolean FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public Set<Set<CompositionData>> WakelockPlusApi;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final CompositionObserverHolder ToggleMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Set<ComposerImpl> ColorUtilsCompanion = new LinkedHashSet();

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final MutableState ColorUtils = SnapshotStateKt.IsEnabledMessageCompanion(PersistentCompositionLocalMapKt.ColorUtilsCompanion(), (SnapshotMutationPolicy<PersistentCompositionLocalHashMap>) SnapshotStateKt.ColorUtils());

        public CompositionContextImpl(int i, boolean z, boolean z2, CompositionObserverHolder compositionObserverHolder) {
            this.IsEnabledMessage = i;
            this.FlutterError = z;
            this.IsEnabledMessageCompanion = z2;
            this.ToggleMessage = compositionObserverHolder;
        }

        public final void IsEnabledMessageCompanion() {
            if (!this.ColorUtilsCompanion.isEmpty()) {
                Set<Set<CompositionData>> set = this.WakelockPlusApi;
                if (set != null) {
                    for (ComposerImpl composerImpl : this.ColorUtilsCompanion) {
                        Iterator<Set<CompositionData>> it = set.iterator();
                        while (it.hasNext()) {
                            it.next().remove(composerImpl.INotificationSideChannelDefault);
                        }
                    }
                }
                this.ColorUtilsCompanion.clear();
            }
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void IsEnabledMessage(Composer p0) {
            Intrinsics.checkNotNull(p0, "");
            super.IsEnabledMessage((ComposerImpl) p0);
            this.ColorUtilsCompanion.add(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void ColorUtils(Composer p0) {
            Set<Set<CompositionData>> set = this.WakelockPlusApi;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    Intrinsics.checkNotNull(p0, "");
                    set2.remove(((ComposerImpl) p0).INotificationSideChannelDefault);
                }
            }
            TypeIntrinsics.asMutableCollection(this.ColorUtilsCompanion).remove(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final CoroutineContext WakelockPlusApiCompanion() {
            return CompositionKt.IsEnabledMessageCompanion(ComposerImpl.this.getWakelockPlusApiCompanion());
        }

        private final PersistentCompositionLocalMap WakelockPlusApiCompanionExternalSyntheticLambda1() {
            return (PersistentCompositionLocalMap) this.ColorUtils.getIsEnabledMessage();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final PersistentCompositionLocalMap WakelockPlusApi() {
            return WakelockPlusApiCompanionExternalSyntheticLambda1();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void FlutterError(Set<CompositionData> p0) {
            HashSet hashSet = this.WakelockPlusApi;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.WakelockPlusApi = hashSet;
            }
            hashSet.add(p0);
        }

        final void ColorUtilsCompanion(PersistentCompositionLocalMap persistentCompositionLocalMap) {
            this.ColorUtils.IsEnabledMessage(persistentCompositionLocalMap);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void IsEnabledMessageCompanion(ControlledComposition p0, Function2<? super Composer, ? super Integer, Unit> p1) {
            ComposerImpl.this.IPostMessageServiceStub.IsEnabledMessageCompanion(p0, p1);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void IsEnabledMessage(MovableContentStateReference p0) {
            ComposerImpl.this.IPostMessageServiceStub.IsEnabledMessage(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void ColorUtilsCompanion() {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.ToggleMessageCompanion--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: Messages_gKt */
        public final CoroutineContext getICustomTabsServiceDefault() {
            return ComposerImpl.this.IPostMessageServiceStub.getICustomTabsServiceDefault();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void FlutterError(MovableContentStateReference p0) {
            ComposerImpl.this.IPostMessageServiceStub.FlutterError(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void ColorUtils(ControlledComposition p0) {
            ComposerImpl.this.IPostMessageServiceStub.ColorUtils(ComposerImpl.this.getWakelockPlusApiCompanion());
            ComposerImpl.this.IPostMessageServiceStub.ColorUtils(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void FlutterError(MovableContentStateReference p0, MovableContentState p1) {
            ComposerImpl.this.IPostMessageServiceStub.FlutterError(p0, p1);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MovableContentState IsEnabledMessageCompanion(MovableContentStateReference p0) {
            return ComposerImpl.this.IPostMessageServiceStub.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void IsEnabledMessage(ControlledComposition p0) {
            ComposerImpl.this.IPostMessageServiceStub.IsEnabledMessage(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void ArtificialStackFrames() {
            ComposerImpl.this.ToggleMessageCompanion++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void IsEnabledMessageCompanion(ControlledComposition p0) {
            ComposerImpl.this.IPostMessageServiceStub.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
        public final CompositionObserverHolder getToggleMessage() {
            return this.ToggleMessage;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public final Set<ComposerImpl> ColorUtils() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final boolean getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final boolean getFlutterError() {
            return this.FlutterError;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final RecomposeScope _BOUNDARY() {
        return IEngagementSignalsCallback_Parcel();
    }

    @Override // androidx.compose.runtime.Composer
    public final void FlutterError(Object p0) {
        ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.runtime.Composer
    public final void ColorUtils(RecomposeScope p0) {
        RecomposeScopeImpl recomposeScopeImpl = p0 instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) p0 : null;
        if (recomposeScopeImpl != null) {
            recomposeScopeImpl.FlutterError |= 1;
        }
    }

    private final PersistentCompositionLocalMap IsEnabledMessageCompanion(PersistentCompositionLocalMap p0, PersistentCompositionLocalMap p1) {
        PersistentCompositionLocalMap.Builder builderIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        builderIsEnabledMessageCompanion.putAll(p1);
        PersistentCompositionLocalMap persistentCompositionLocalMapFlutterError = builderIsEnabledMessageCompanion.FlutterError();
        Object obj = ComposerKt.Messages_gKt;
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(204, obj, GroupKind.Companion.FlutterError(), (Object) null);
        IPostMessageService_Parcel();
        WakelockPlusApiCompanion(persistentCompositionLocalMapFlutterError);
        IPostMessageService_Parcel();
        WakelockPlusApiCompanion(p1);
        ColorUtilsCompanion(false);
        return persistentCompositionLocalMapFlutterError;
    }

    final <R> R FlutterError(ControlledComposition p0, ControlledComposition p1, Integer p2, List<Pair<RecomposeScopeImpl, IdentityArraySet<Object>>> p3, Function0<? extends R> p4) {
        R rInvoke;
        boolean z = this.IEngagementSignalsCallback;
        int i = this.IEngagementSignalsCallbackStubProxy;
        try {
            this.IEngagementSignalsCallback = true;
            this.IEngagementSignalsCallbackStubProxy = 0;
            int size = p3.size();
            for (int i2 = 0; i2 < size; i2++) {
                Pair<RecomposeScopeImpl, IdentityArraySet<Object>> pair = p3.get(i2);
                RecomposeScopeImpl recomposeScopeImplComponent1 = pair.component1();
                IdentityArraySet<Object> identityArraySetComponent2 = pair.component2();
                if (identityArraySetComponent2 == null) {
                    ColorUtils(recomposeScopeImplComponent1, (Object) null);
                } else {
                    Object[] objArr = identityArraySetComponent2.ColorUtilsCompanion;
                    int colorUtils = identityArraySetComponent2.getColorUtils();
                    for (int i3 = 0; i3 < colorUtils; i3++) {
                        Object obj = objArr[i3];
                        Intrinsics.checkNotNull(obj, "");
                        ColorUtils(recomposeScopeImplComponent1, obj);
                    }
                }
            }
            if (p0 != null) {
                rInvoke = (R) p0.IsEnabledMessageCompanion(p1, p2 != null ? p2.intValue() : -1, p4);
                if (rInvoke == null) {
                }
                return rInvoke;
            }
            rInvoke = p4.invoke();
            return rInvoke;
        } finally {
            this.IEngagementSignalsCallback = z;
            this.IEngagementSignalsCallbackStubProxy = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        kotlin.collections.CollectionsKt.sortWith(r10.IEngagementSignalsCallbackDefault, androidx.compose.runtime.ComposerKt.ColorUtilsCompanion);
        r10.IEngagementSignalsCallbackStubProxy = 0;
        r10.IEngagementSignalsCallback = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        r10.ITrustedWebActivityService = r10.INotificationSideChannelDefault.FlutterError();
        r11 = androidx.compose.runtime.GroupKind.INSTANCE;
        IsEnabledMessageCompanion(100, (java.lang.Object) null, androidx.compose.runtime.GroupKind.Companion.FlutterError(), (java.lang.Object) null);
        r10.IPostMessageServiceStub.ArtificialStackFrames();
        r10.IPostMessageServiceStubProxy = r10.IPostMessageServiceStub.WakelockPlusApi();
        r10.ITrustedWebActivityServiceDefault.FlutterError(r10.ITrustedWebActivityCallbackStubProxy ? 1 : 0);
        r11 = r10.IPostMessageServiceStubProxy;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0086, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(IPostMessageService_Parcel(), r11) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        WakelockPlusApiCompanion(r11);
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008d, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        r10.ITrustedWebActivityCallbackStubProxy = r11;
        r10.IPostMessageService_Parcel = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
    
        if (r10._BOUNDARY != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0096, code lost:
    
        r10._BOUNDARY = r10.IPostMessageServiceStub.getFlutterError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a0, code lost:
    
        if (r10.ITrustedWebActivityService_Parcel != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        r10.ITrustedWebActivityService_Parcel = r10.IPostMessageServiceStub.getIsEnabledMessageCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        r11 = (java.util.Set) androidx.compose.runtime.CompositionLocalMapKt.ColorUtilsCompanion(r10.IPostMessageServiceStubProxy, androidx.compose.runtime.tooling.InspectionTablesKt.ColorUtilsCompanion());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b8, code lost:
    
        if (r11 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
    
        r11.add(r10.INotificationSideChannelDefault);
        r10.IPostMessageServiceStub.FlutterError(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c4, code lost:
    
        r11 = r10.IPostMessageServiceStub.getIsEnabledMessage();
        r2 = androidx.compose.runtime.GroupKind.INSTANCE;
        IsEnabledMessageCompanion(r11, (java.lang.Object) null, androidx.compose.runtime.GroupKind.Companion.FlutterError(), (java.lang.Object) null);
        r11 = IPostMessageService_Parcel();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d7, code lost:
    
        if (r11 == r12) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d9, code lost:
    
        if (r12 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
    
        WakelockPlusApiCompanion(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e1, code lost:
    
        r2 = r10.ArtificialStackFrames;
        r4 = androidx.compose.runtime.SnapshotStateKt.ColorUtilsCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e9, code lost:
    
        r4.FlutterError(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ee, code lost:
    
        if (r12 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f0, code lost:
    
        r11 = androidx.compose.runtime.ComposerKt.ColorUtils;
        r5 = androidx.compose.runtime.GroupKind.INSTANCE;
        IsEnabledMessageCompanion(200, r11, androidx.compose.runtime.GroupKind.Companion.FlutterError(), (java.lang.Object) null);
        androidx.compose.runtime.ActualJvm_jvmKt.FlutterError(r10, r12);
        ColorUtilsCompanion(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0108, code lost:
    
        if (r10.ICustomTabsCallbackDefault != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010c, code lost:
    
        if (r10.ITrustedWebActivityCallbackStubProxy == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010e, code lost:
    
        if (r11 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0116, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11, androidx.compose.runtime.Composer.Companion.ColorUtils) != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        r12 = androidx.compose.runtime.ComposerKt.ColorUtils;
        r5 = androidx.compose.runtime.GroupKind.INSTANCE;
        IsEnabledMessageCompanion(200, r12, androidx.compose.runtime.GroupKind.Companion.FlutterError(), (java.lang.Object) null);
        androidx.compose.runtime.ActualJvm_jvmKt.FlutterError(r10, (kotlin.jvm.functions.Function2) kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r11, 2));
        ColorUtilsCompanion(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x013a, code lost:
    
        if (r10.IEngagementSignalsCallbackDefault.isEmpty() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013c, code lost:
    
        r10.CoroutineDebuggingKt += r10.ITrustedWebActivityService.ToggleMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0148, code lost:
    
        r11 = r10.ITrustedWebActivityService;
        r12 = r11.ColorUtils;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014e, code lost:
    
        if (r12 >= r11.IsEnabledMessageCompanion) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0150, code lost:
    
        r12 = androidx.compose.runtime.SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(r11.WakelockPlusApi, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0157, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0158, code lost:
    
        r2 = r11.ColorUtils;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015c, code lost:
    
        if (r2 >= r11.IsEnabledMessageCompanion) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x015e, code lost:
    
        r5 = r11.WakelockPlusApi;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0164, code lost:
    
        if (androidx.compose.runtime.SlotTableKt.ToggleMessageCompanion(r5, r2) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0166, code lost:
    
        r2 = r11.WakelockPlusApiCompanioncodec2[androidx.compose.runtime.SlotTableKt.WakelockPlusApiCompanioncodec2(r5, r2)];
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x016f, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0170, code lost:
    
        r5 = r11.ColorUtilsCompanion();
        IsEnabledMessage(r12, r2, r5);
        IsEnabledMessage(androidx.compose.runtime.SlotTableKt.Messages_gKt(r11.WakelockPlusApi, r11.ColorUtils), (java.lang.Object) null);
        ITrustedWebActivityCallback();
        r11.IsEnabledMessage();
        IsEnabledMessageCompanion(r12, r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x018b, code lost:
    
        r4.IsEnabledMessage(r4.ColorUtils - 1);
        ColorUtilsCompanion(false);
        r10.IPostMessageServiceStub.ColorUtilsCompanion();
        ColorUtilsCompanion(false);
        r10.FlutterError.FlutterError();
        r11 = r10.FlutterError;
        r11.IsEnabledMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01aa, code lost:
    
        if (r11.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01b4, code lost:
    
        if (r10.ITrustedWebActivityCallback.IsEnabledMessageCompanion.isEmpty() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01b6, code lost:
    
        ICustomTabsService_Parcel();
        r11 = r10.ITrustedWebActivityService;
        r11.FlutterError = true;
        r11.WakelockPlusApiCodec.ColorUtils(r11, r11.WakelockPlusApiCompanionExternalSyntheticLambda1);
        r10.ICustomTabsCallbackDefault = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01c6, code lost:
    
        r10.IEngagementSignalsCallback = false;
        r10.IEngagementSignalsCallbackDefault.clear();
        ICustomTabsServiceStub();
        r11 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01d4, code lost:
    
        androidx.compose.runtime.ComposerKt.IsEnabledMessage("Start/end imbalance".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e2, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e3, code lost:
    
        androidx.compose.runtime.ComposerKt.IsEnabledMessage("Missed recording an endGroup()".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01f1, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01f2, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01f3, code lost:
    
        r4.IsEnabledMessage(r4.ColorUtils - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f9, code lost:
    
        throw r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01fa, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01fb, code lost:
    
        r10.IEngagementSignalsCallback = false;
        r10.IEngagementSignalsCallbackDefault.clear();
        IEngagementSignalsCallbackDefault();
        ICustomTabsServiceStub();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0208, code lost:
    
        throw r11;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void IsEnabledMessage(androidx.compose.runtime.collection.IdentityArrayMap<androidx.compose.runtime.RecomposeScopeImpl, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>> r11, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.IsEnabledMessage(androidx.compose.runtime.collection.IdentityArrayMap, kotlin.jvm.functions.Function2):void");
    }

    final void ICustomTabsServiceStub() {
        if (this.INotificationSideChannelStubProxy.FlutterError) {
            SlotTable slotTable = new SlotTable();
            this.ICustomTabsServiceDefault = slotTable;
            SlotWriter slotWriterColorUtils = slotTable.ColorUtils();
            slotWriterColorUtils.IsEnabledMessageCompanion();
            this.INotificationSideChannelStubProxy = slotWriterColorUtils;
            return;
        }
        ComposerKt.IsEnabledMessage("Check failed".toString());
        throw new KotlinNothingValueException();
    }

    private final PersistentCompositionLocalMap IEngagementSignalsCallbackStub() {
        PersistentCompositionLocalMap persistentCompositionLocalMap = this.IPostMessageService_Parcel;
        return persistentCompositionLocalMap != null ? persistentCompositionLocalMap : ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
    }

    private final PersistentCompositionLocalMap ColorUtils(int p0) {
        Object obj;
        PersistentCompositionLocalMap persistentCompositionLocalMap;
        if (this.ICustomTabsCallbackStub && this.INotificationSideChannel_Parcel) {
            int iArtificialStackFrames = this.INotificationSideChannelStubProxy.WakelockPlusApiCompanioncodec2;
            while (iArtificialStackFrames > 0) {
                SlotWriter slotWriter = this.INotificationSideChannelStubProxy;
                if (SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(slotWriter.ToggleMessageCompanion, iArtificialStackFrames >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + iArtificialStackFrames : iArtificialStackFrames) == 202 && Intrinsics.areEqual(this.INotificationSideChannelStubProxy.Messages_gKt(iArtificialStackFrames), ComposerKt.IsEnabledMessageCompanion)) {
                    Object objToggleMessageCompanion = this.INotificationSideChannelStubProxy.ToggleMessageCompanion(iArtificialStackFrames);
                    Intrinsics.checkNotNull(objToggleMessageCompanion, "");
                    PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) objToggleMessageCompanion;
                    this.IPostMessageService_Parcel = persistentCompositionLocalMap2;
                    return persistentCompositionLocalMap2;
                }
                SlotWriter slotWriter2 = this.INotificationSideChannelStubProxy;
                int[] iArr = slotWriter2.ToggleMessageCompanion;
                if (iArtificialStackFrames >= slotWriter2.WakelockPlusApiCompanion) {
                    iArtificialStackFrames += slotWriter2.ToggleMessage;
                }
                iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(iArr, iArtificialStackFrames);
                if (iArtificialStackFrames <= -2) {
                    iArtificialStackFrames = ((slotWriter2.ToggleMessageCompanion.length / 5) - slotWriter2.ToggleMessage) + iArtificialStackFrames + 2;
                }
            }
        }
        if (this.ITrustedWebActivityService.ToggleMessageCompanion > 0) {
            while (p0 > 0) {
                if (SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(this.ITrustedWebActivityService.WakelockPlusApi, p0) == 202) {
                    SlotReader slotReader = this.ITrustedWebActivityService;
                    int[] iArr2 = slotReader.WakelockPlusApi;
                    if (Intrinsics.areEqual(SlotTableKt.ToggleMessageCompanion(iArr2, p0) ? slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCompanioncodec2(iArr2, p0)] : null, ComposerKt.IsEnabledMessageCompanion)) {
                        IntMap<PersistentCompositionLocalMap> intMap = this.ITrustedWebActivityCallback_Parcel;
                        if (intMap == null || (persistentCompositionLocalMap = intMap.ColorUtils.get(p0)) == null) {
                            SlotReader slotReader2 = this.ITrustedWebActivityService;
                            int[] iArr3 = slotReader2.WakelockPlusApi;
                            if (!SlotTableKt.ToggleMessage(iArr3, p0)) {
                                obj = Composer.Companion.ColorUtils;
                            } else {
                                obj = slotReader2.WakelockPlusApiCompanioncodec2[SlotTableKt.FlutterError(iArr3, p0)];
                            }
                            Intrinsics.checkNotNull(obj, "");
                            persistentCompositionLocalMap = (PersistentCompositionLocalMap) obj;
                        }
                        this.IPostMessageService_Parcel = persistentCompositionLocalMap;
                        return persistentCompositionLocalMap;
                    }
                }
                p0 = SlotTableKt.ArtificialStackFrames(this.ITrustedWebActivityService.WakelockPlusApi, p0);
            }
        }
        PersistentCompositionLocalMap persistentCompositionLocalMap3 = this.IPostMessageServiceStubProxy;
        this.IPostMessageService_Parcel = persistentCompositionLocalMap3;
        return persistentCompositionLocalMap3;
    }

    private final void ColorUtilsCompanion(boolean p0) {
        boolean z;
        int i;
        int i2;
        int i3;
        Operations operations;
        int i4;
        Set set;
        List<KeyInfo> list;
        LinkedHashSet linkedHashSet;
        int i5;
        int i6;
        if (this.ICustomTabsCallbackStub) {
            int i7 = this.INotificationSideChannelStubProxy.WakelockPlusApiCompanioncodec2;
            SlotWriter slotWriter = this.INotificationSideChannelStubProxy;
            IsEnabledMessageCompanion(SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(slotWriter.ToggleMessageCompanion, i7 >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i7 : i7), this.INotificationSideChannelStubProxy.Messages_gKt(i7), this.INotificationSideChannelStubProxy.ToggleMessageCompanion(i7));
        } else {
            int i8 = this.ITrustedWebActivityService.ToggleMessage;
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(this.ITrustedWebActivityService.WakelockPlusApi, i8);
            SlotReader slotReader = this.ITrustedWebActivityService;
            int[] iArr = slotReader.WakelockPlusApi;
            Object obj = SlotTableKt.ToggleMessageCompanion(iArr, i8) ? slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCompanioncodec2(iArr, i8)] : null;
            SlotReader slotReader2 = this.ITrustedWebActivityService;
            int[] iArr2 = slotReader2.WakelockPlusApi;
            IsEnabledMessageCompanion(iWakelockPlusApiCompanionExternalSyntheticLambda1, obj, SlotTableKt.ToggleMessage(iArr2, i8) ? slotReader2.WakelockPlusApiCompanioncodec2[SlotTableKt.FlutterError(iArr2, i8)] : Composer.Companion.ColorUtils);
        }
        int i9 = this.CoroutineDebuggingKt;
        Pending pending = this.ITrustedWebActivityCallbackDefault;
        if (pending != null && pending.IsEnabledMessageCompanion().size() > 0) {
            List<KeyInfo> listIsEnabledMessageCompanion = pending.IsEnabledMessageCompanion();
            List<KeyInfo> list2 = pending.ToggleMessageCompanion;
            Set setIsEnabledMessage = ListUtilsKt.IsEnabledMessage(list2);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            int size = list2.size();
            int size2 = listIsEnabledMessageCompanion.size();
            int i10 = 0;
            int i11 = 0;
            int iIsEnabledMessage = 0;
            while (i10 < size2) {
                KeyInfo keyInfo = listIsEnabledMessageCompanion.get(i10);
                if (setIsEnabledMessage.contains(keyInfo)) {
                    set = setIsEnabledMessage;
                    if (!linkedHashSet2.contains(keyInfo)) {
                        if (i11 < size) {
                            KeyInfo keyInfo2 = list2.get(i11);
                            if (keyInfo2 != keyInfo) {
                                int iIsEnabledMessageCompanion = pending.IsEnabledMessageCompanion(keyInfo2);
                                linkedHashSet2.add(keyInfo2);
                                if (iIsEnabledMessageCompanion != iIsEnabledMessage) {
                                    int iIsEnabledMessage2 = pending.IsEnabledMessage(keyInfo2);
                                    ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
                                    int colorUtilsCompanion = pending.getColorUtilsCompanion() + iIsEnabledMessageCompanion;
                                    list = list2;
                                    int colorUtilsCompanion2 = iIsEnabledMessage + pending.getColorUtilsCompanion();
                                    linkedHashSet = linkedHashSet2;
                                    if (iIsEnabledMessage2 > 0) {
                                        int i12 = composerChangeListWriter.WakelockPlusApi;
                                        i5 = size;
                                        if (i12 > 0) {
                                            i6 = size2;
                                            if (composerChangeListWriter.Messages_gKt == colorUtilsCompanion - i12 && composerChangeListWriter.ToggleMessage == colorUtilsCompanion2 - i12) {
                                                composerChangeListWriter.WakelockPlusApi = i12 + iIsEnabledMessage2;
                                            }
                                        } else {
                                            i6 = size2;
                                        }
                                        composerChangeListWriter.IsEnabledMessageCompanion();
                                        composerChangeListWriter.Messages_gKt = colorUtilsCompanion;
                                        composerChangeListWriter.ToggleMessage = colorUtilsCompanion2;
                                        composerChangeListWriter.WakelockPlusApi = iIsEnabledMessage2;
                                    } else {
                                        i5 = size;
                                        i6 = size2;
                                    }
                                    if (iIsEnabledMessageCompanion > iIsEnabledMessage) {
                                        for (GroupInfo groupInfo : pending.FlutterError.values()) {
                                            int i13 = groupInfo.ColorUtils;
                                            if (iIsEnabledMessageCompanion <= i13 && i13 < iIsEnabledMessageCompanion + iIsEnabledMessage2) {
                                                groupInfo.ColorUtils = (i13 - iIsEnabledMessageCompanion) + iIsEnabledMessage;
                                            } else if (iIsEnabledMessage <= i13 && i13 < iIsEnabledMessageCompanion) {
                                                groupInfo.ColorUtils = i13 + iIsEnabledMessage2;
                                            }
                                        }
                                    } else if (iIsEnabledMessage > iIsEnabledMessageCompanion) {
                                        for (GroupInfo groupInfo2 : pending.FlutterError.values()) {
                                            int i14 = groupInfo2.ColorUtils;
                                            if (iIsEnabledMessageCompanion <= i14 && i14 < iIsEnabledMessageCompanion + iIsEnabledMessage2) {
                                                groupInfo2.ColorUtils = (i14 - iIsEnabledMessageCompanion) + iIsEnabledMessage;
                                            } else if (iIsEnabledMessageCompanion + 1 <= i14 && i14 < iIsEnabledMessage) {
                                                groupInfo2.ColorUtils = i14 - iIsEnabledMessage2;
                                            }
                                        }
                                    }
                                } else {
                                    list = list2;
                                    linkedHashSet = linkedHashSet2;
                                    i5 = size;
                                    i6 = size2;
                                }
                            } else {
                                list = list2;
                                linkedHashSet = linkedHashSet2;
                                i5 = size;
                                i6 = size2;
                                i10++;
                            }
                            i11++;
                            iIsEnabledMessage += pending.IsEnabledMessage(keyInfo2);
                        } else {
                            list = list2;
                            linkedHashSet = linkedHashSet2;
                            i5 = size;
                            i6 = size2;
                        }
                    }
                    setIsEnabledMessage = set;
                    linkedHashSet2 = linkedHashSet;
                    list2 = list;
                    size = i5;
                    size2 = i6;
                } else {
                    this.FlutterError.FlutterError(pending.IsEnabledMessageCompanion(keyInfo) + pending.getColorUtilsCompanion(), keyInfo.getIsEnabledMessage());
                    pending.ColorUtilsCompanion(keyInfo.getColorUtils(), 0);
                    ComposerChangeListWriter composerChangeListWriter2 = this.FlutterError;
                    set = setIsEnabledMessage;
                    composerChangeListWriter2.WakelockPlusApiCompanionExternalSyntheticLambda1 += keyInfo.getColorUtils() - composerChangeListWriter2.ColorUtilsCompanion.ITrustedWebActivityService.ColorUtils;
                    this.ITrustedWebActivityService.IsEnabledMessageCompanion(keyInfo.getColorUtils());
                    IsEnabledMessageCompanion(this, this.ITrustedWebActivityService.ColorUtils, false, 0);
                    this.FlutterError.IsEnabledMessageCompanion();
                    ComposerChangeListWriter composerChangeListWriter3 = this.FlutterError;
                    composerChangeListWriter3.FlutterError(false);
                    composerChangeListWriter3.ColorUtilsCompanion();
                    composerChangeListWriter3.IsEnabledMessage.ColorUtils.ColorUtils(Operation.RemoveCurrentGroup.INSTANCE);
                    int i15 = composerChangeListWriter3.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    SlotReader slotReader3 = composerChangeListWriter3.ColorUtilsCompanion.ITrustedWebActivityService;
                    composerChangeListWriter3.WakelockPlusApiCompanionExternalSyntheticLambda1 = i15 + SlotTableKt.WakelockPlusApi(slotReader3.WakelockPlusApi, slotReader3.ColorUtils);
                    this.ITrustedWebActivityService.ToggleMessage();
                    ComposerKt.IsEnabledMessage(this.IEngagementSignalsCallbackDefault, keyInfo.getColorUtils(), keyInfo.getColorUtils() + SlotTableKt.WakelockPlusApi(this.ITrustedWebActivityService.WakelockPlusApi, keyInfo.getColorUtils()));
                }
                list = list2;
                linkedHashSet = linkedHashSet2;
                i5 = size;
                i6 = size2;
                i10++;
                setIsEnabledMessage = set;
                linkedHashSet2 = linkedHashSet;
                list2 = list;
                size = i5;
                size2 = i6;
            }
            this.FlutterError.IsEnabledMessageCompanion();
            if (listIsEnabledMessageCompanion.size() > 0) {
                ComposerChangeListWriter composerChangeListWriter4 = this.FlutterError;
                composerChangeListWriter4.WakelockPlusApiCompanionExternalSyntheticLambda1 += this.ITrustedWebActivityService.IsEnabledMessageCompanion - composerChangeListWriter4.ColorUtilsCompanion.ITrustedWebActivityService.ColorUtils;
                this.ITrustedWebActivityService.Messages_gKt();
            }
        }
        int i16 = this.IEngagementSignalsCallbackStubProxy;
        while (true) {
            SlotReader slotReader4 = this.ITrustedWebActivityService;
            if (slotReader4.WakelockPlusApiCompanion > 0 || slotReader4.ColorUtils == slotReader4.IsEnabledMessageCompanion) {
                break;
            }
            int i17 = this.ITrustedWebActivityService.ColorUtils;
            IsEnabledMessageCompanion(this, this.ITrustedWebActivityService.ColorUtils, false, 0);
            this.FlutterError.IsEnabledMessageCompanion();
            ComposerChangeListWriter composerChangeListWriter5 = this.FlutterError;
            composerChangeListWriter5.FlutterError(false);
            composerChangeListWriter5.ColorUtilsCompanion();
            composerChangeListWriter5.IsEnabledMessage.ColorUtils.ColorUtils(Operation.RemoveCurrentGroup.INSTANCE);
            int i18 = composerChangeListWriter5.WakelockPlusApiCompanionExternalSyntheticLambda1;
            SlotReader slotReader5 = composerChangeListWriter5.ColorUtilsCompanion.ITrustedWebActivityService;
            composerChangeListWriter5.WakelockPlusApiCompanionExternalSyntheticLambda1 = i18 + SlotTableKt.WakelockPlusApi(slotReader5.WakelockPlusApi, slotReader5.ColorUtils);
            this.FlutterError.FlutterError(i16, this.ITrustedWebActivityService.ToggleMessage());
            ComposerKt.IsEnabledMessage(this.IEngagementSignalsCallbackDefault, i17, this.ITrustedWebActivityService.ColorUtils);
        }
        boolean z2 = this.ICustomTabsCallbackStub;
        if (z2) {
            if (p0) {
                FixupList fixupList = this.ICustomTabsCallback_Parcel;
                if (fixupList.IsEnabledMessage.Messages_gKt == 0) {
                    ComposerKt.IsEnabledMessage("Cannot end node insertion, there are no pending operations that can be realized.".toString());
                    throw new KotlinNothingValueException();
                }
                Operations operations2 = fixupList.IsEnabledMessage;
                Operations operations3 = fixupList.ColorUtils;
                if (operations2.Messages_gKt == 0) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                Operation[] operationArr = operations2.ColorUtils;
                int i19 = operations2.Messages_gKt - 1;
                operations2.Messages_gKt = i19;
                Operation operation = operationArr[i19];
                Intrinsics.checkNotNull(operation);
                operations2.ColorUtils[operations2.Messages_gKt] = null;
                operations3.IsEnabledMessageCompanion(operation);
                int i20 = operations2.FlutterError;
                int i21 = operations3.FlutterError;
                int isEnabledMessage = operation.getIsEnabledMessage();
                for (int i22 = 0; i22 < isEnabledMessage; i22++) {
                    i21--;
                    i20--;
                    Object[] objArr = operations3.ColorUtilsCompanion;
                    Object[] objArr2 = operations2.ColorUtilsCompanion;
                    objArr[i21] = objArr2[i20];
                    objArr2[i20] = null;
                }
                int i23 = operations2.IsEnabledMessageCompanion;
                int i24 = operations3.IsEnabledMessageCompanion;
                int colorUtilsCompanion3 = operation.getColorUtilsCompanion();
                for (int i25 = 0; i25 < colorUtilsCompanion3; i25++) {
                    i24--;
                    i23--;
                    int[] iArr3 = operations3.IsEnabledMessage;
                    int[] iArr4 = operations2.IsEnabledMessage;
                    iArr3[i24] = iArr4[i23];
                    iArr4[i23] = 0;
                }
                operations2.FlutterError -= operation.getIsEnabledMessage();
                operations2.IsEnabledMessageCompanion -= operation.getColorUtilsCompanion();
                i9 = 1;
            }
            SlotReader slotReader6 = this.ITrustedWebActivityService;
            int i26 = slotReader6.WakelockPlusApiCompanion;
            if (i26 <= 0) {
                throw new IllegalArgumentException("Unbalanced begin/end empty".toString());
            }
            slotReader6.WakelockPlusApiCompanion = i26 - 1;
            int i27 = this.INotificationSideChannelStubProxy.WakelockPlusApiCompanioncodec2;
            this.INotificationSideChannelStubProxy.IsEnabledMessage();
            if (this.ITrustedWebActivityService.WakelockPlusApiCompanion > 0) {
                z = z2;
            } else {
                int i28 = (-2) - i27;
                this.INotificationSideChannelStubProxy.ColorUtilsCompanion();
                this.INotificationSideChannelStubProxy.IsEnabledMessageCompanion();
                Anchor anchor = this.ICustomTabsService;
                if (this.ICustomTabsCallback_Parcel.ColorUtils.Messages_gKt == 0) {
                    ComposerChangeListWriter composerChangeListWriter6 = this.FlutterError;
                    SlotTable slotTable = this.ICustomTabsServiceDefault;
                    composerChangeListWriter6.IsEnabledMessage();
                    composerChangeListWriter6.FlutterError(false);
                    composerChangeListWriter6.ColorUtilsCompanion();
                    Operations operations4 = composerChangeListWriter6.IsEnabledMessage.ColorUtils;
                    Operation.InsertSlots insertSlots = Operation.InsertSlots.INSTANCE;
                    operations4.IsEnabledMessageCompanion(insertSlots);
                    z = z2;
                    Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations4);
                    Operation.InsertSlots insertSlots2 = Operation.InsertSlots.INSTANCE;
                    i3 = i9;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), anchor);
                    Operation.InsertSlots insertSlots3 = Operation.InsertSlots.INSTANCE;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(1), slotTable);
                    if (operations4.ToggleMessage != Operations.ColorUtils(insertSlots.getColorUtilsCompanion()) || operations4.WakelockPlusApi != Operations.ColorUtils(insertSlots.getIsEnabledMessage())) {
                        StringBuilder sb = new StringBuilder();
                        int colorUtilsCompanion4 = insertSlots.getColorUtilsCompanion();
                        int i29 = 0;
                        for (int i30 = 0; i30 < colorUtilsCompanion4; i30++) {
                            if (((1 << i30) & operations4.ToggleMessage) != 0) {
                                if (i29 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(insertSlots.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i30)));
                                i29++;
                            }
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        StringBuilder sb2 = new StringBuilder();
                        int isEnabledMessage2 = insertSlots.getIsEnabledMessage();
                        int i31 = 0;
                        int i32 = 0;
                        while (i32 < isEnabledMessage2) {
                            if (((1 << i32) & operations4.WakelockPlusApi) != 0) {
                                if (i29 > 0) {
                                    sb2.append(", ");
                                }
                                i4 = isEnabledMessage2;
                                sb2.append(insertSlots.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i32)));
                                i31++;
                            } else {
                                i4 = isEnabledMessage2;
                            }
                            i32++;
                            isEnabledMessage2 = i4;
                        }
                        String string2 = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "");
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(insertSlots);
                        sb3.append(". Not all arguments were provided. Missing ");
                        sb3.append(i29);
                        sb3.append(" int arguments (");
                        sb3.append(string);
                        sb3.append(") and ");
                        sb3.append(i31);
                        sb3.append(" object arguments (");
                        sb3.append(string2);
                        sb3.append(").");
                        throw new IllegalStateException(sb3.toString().toString());
                    }
                } else {
                    i3 = i9;
                    z = z2;
                    ComposerChangeListWriter composerChangeListWriter7 = this.FlutterError;
                    SlotTable slotTable2 = this.ICustomTabsServiceDefault;
                    FixupList fixupList2 = this.ICustomTabsCallback_Parcel;
                    composerChangeListWriter7.IsEnabledMessage();
                    composerChangeListWriter7.FlutterError(false);
                    composerChangeListWriter7.ColorUtilsCompanion();
                    Operations operations5 = composerChangeListWriter7.IsEnabledMessage.ColorUtils;
                    Operation.InsertSlotsWithFixups insertSlotsWithFixups = Operation.InsertSlotsWithFixups.INSTANCE;
                    operations5.IsEnabledMessageCompanion(insertSlotsWithFixups);
                    Operations operationsColorUtilsCompanion2 = Operations.WriteScope.ColorUtilsCompanion(operations5);
                    Operation.InsertSlotsWithFixups insertSlotsWithFixups2 = Operation.InsertSlotsWithFixups.INSTANCE;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(0), anchor);
                    Operation.InsertSlotsWithFixups insertSlotsWithFixups3 = Operation.InsertSlotsWithFixups.INSTANCE;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(1), slotTable2);
                    Operation.InsertSlotsWithFixups insertSlotsWithFixups4 = Operation.InsertSlotsWithFixups.INSTANCE;
                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(2), fixupList2);
                    if (operations5.ToggleMessage != Operations.ColorUtils(insertSlotsWithFixups.getColorUtilsCompanion()) || operations5.WakelockPlusApi != Operations.ColorUtils(insertSlotsWithFixups.getIsEnabledMessage())) {
                        int i33 = 0;
                        StringBuilder sb4 = new StringBuilder();
                        int colorUtilsCompanion5 = insertSlotsWithFixups.getColorUtilsCompanion();
                        int i34 = 0;
                        for (int i35 = 0; i35 < colorUtilsCompanion5; i35++) {
                            if (((1 << i35) & operations5.ToggleMessage) != 0) {
                                if (i34 > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(insertSlotsWithFixups.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i35)));
                                i34++;
                            }
                        }
                        String string3 = sb4.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "");
                        StringBuilder sb5 = new StringBuilder();
                        int isEnabledMessage3 = insertSlotsWithFixups.getIsEnabledMessage();
                        int i36 = 0;
                        while (i33 < isEnabledMessage3) {
                            if (((1 << i33) & operations5.WakelockPlusApi) != 0) {
                                if (i34 > 0) {
                                    sb5.append(", ");
                                }
                                operations = operations5;
                                sb5.append(insertSlotsWithFixups.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i33)));
                                i36++;
                            } else {
                                operations = operations5;
                            }
                            i33++;
                            operations5 = operations;
                        }
                        String string4 = sb5.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "");
                        StringBuilder sb6 = new StringBuilder("Error while pushing ");
                        sb6.append(insertSlotsWithFixups);
                        sb6.append(". Not all arguments were provided. Missing ");
                        sb6.append(i34);
                        sb6.append(" int arguments (");
                        sb6.append(string3);
                        sb6.append(") and ");
                        sb6.append(i36);
                        sb6.append(" object arguments (");
                        sb6.append(string4);
                        sb6.append(").");
                        throw new IllegalStateException(sb6.toString().toString());
                    }
                    this.ICustomTabsCallback_Parcel = new FixupList();
                }
                this.ICustomTabsCallbackStub = false;
                if (this.INotificationSideChannelDefault.IsEnabledMessageCompanion == 0) {
                    i9 = i3;
                } else {
                    IsEnabledMessage(i28, 0);
                    i9 = i3;
                    IsEnabledMessageCompanion(i28, i9);
                }
            }
        } else {
            z = z2;
            if (p0) {
                this.FlutterError.ColorUtils();
            }
            ComposerChangeListWriter composerChangeListWriter8 = this.FlutterError;
            int i37 = composerChangeListWriter8.ColorUtilsCompanion.ITrustedWebActivityService.ToggleMessage;
            IntStack intStack = composerChangeListWriter8.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (intStack.ColorUtilsCompanion > 0) {
                i = 1;
                i2 = intStack.IsEnabledMessageCompanion[intStack.ColorUtilsCompanion - 1];
            } else {
                i = 1;
                i2 = -1;
            }
            if (i2 > i37) {
                ComposerKt.IsEnabledMessage("Missed recording an endGroup".toString());
                throw new KotlinNothingValueException();
            }
            IntStack intStack2 = composerChangeListWriter8.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if ((intStack2.ColorUtilsCompanion > 0 ? intStack2.IsEnabledMessageCompanion[intStack2.ColorUtilsCompanion - i] : -1) == i37) {
                composerChangeListWriter8.FlutterError(false);
                IntStack intStack3 = composerChangeListWriter8.WakelockPlusApiCompanionExternalSyntheticLambda0;
                int[] iArr5 = intStack3.IsEnabledMessageCompanion;
                int i38 = intStack3.ColorUtilsCompanion - i;
                intStack3.ColorUtilsCompanion = i38;
                int i39 = iArr5[i38];
                composerChangeListWriter8.IsEnabledMessage.ColorUtils.ColorUtils(Operation.EndCurrentGroup.INSTANCE);
            }
            int i40 = this.ITrustedWebActivityService.ToggleMessage;
            if (i9 != ColorUtilsCompanion(i40)) {
                IsEnabledMessageCompanion(i40, i9);
            }
            if (p0) {
                i9 = 1;
            }
            this.ITrustedWebActivityService.IsEnabledMessage();
            this.FlutterError.IsEnabledMessageCompanion();
        }
        Stack<Pending> stack = this.ITrustedWebActivityCallback;
        Pending pendingRemove = stack.IsEnabledMessageCompanion.remove(stack.IsEnabledMessageCompanion.size() - 1);
        if (pendingRemove != null && !z) {
            pendingRemove.IsEnabledMessageCompanion++;
        }
        this.ITrustedWebActivityCallbackDefault = pendingRemove;
        IntStack intStack4 = this.IEngagementSignalsCallbackStub;
        int[] iArr6 = intStack4.IsEnabledMessageCompanion;
        int i41 = intStack4.ColorUtilsCompanion - 1;
        intStack4.ColorUtilsCompanion = i41;
        this.IEngagementSignalsCallbackStubProxy = iArr6[i41] + i9;
        IntStack intStack5 = this.ICustomTabsCallback;
        int[] iArr7 = intStack5.IsEnabledMessageCompanion;
        int i42 = intStack5.ColorUtilsCompanion - 1;
        intStack5.ColorUtilsCompanion = i42;
        this.CoroutineDebuggingKt = iArr7[i42] + i9;
    }

    private final void IPostMessageServiceDefault() {
        if (this.INotificationSideChannelStubProxy.FlutterError) {
            SlotWriter slotWriterColorUtils = this.ICustomTabsServiceDefault.ColorUtils();
            this.INotificationSideChannelStubProxy = slotWriterColorUtils;
            int i = slotWriterColorUtils.ColorUtilsCompanion;
            slotWriterColorUtils.IsEnabledMessage = i;
            int[] iArr = slotWriterColorUtils.ToggleMessageCompanion;
            if (i >= slotWriterColorUtils.WakelockPlusApiCompanion) {
                i += slotWriterColorUtils.ToggleMessage;
            }
            slotWriterColorUtils.IsEnabledMessageCompanion = slotWriterColorUtils.IsEnabledMessage(iArr, i);
            this.INotificationSideChannel_Parcel = false;
            this.IPostMessageService_Parcel = null;
        }
    }

    private final void ITrustedWebActivityCallback() {
        boolean z = this.IEngagementSignalsCallback;
        this.IEngagementSignalsCallback = true;
        int i = this.ITrustedWebActivityService.ToggleMessage;
        int iWakelockPlusApi = SlotTableKt.WakelockPlusApi(this.ITrustedWebActivityService.WakelockPlusApi, i) + i;
        int i2 = this.IEngagementSignalsCallbackStubProxy;
        int i3 = this.Messages_gKt;
        int i4 = this.CoroutineDebuggingKt;
        Invalidation invalidationIsEnabledMessageCompanion = ComposerKt.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault, this.ITrustedWebActivityService.ColorUtils, iWakelockPlusApi);
        int i5 = i;
        boolean z2 = false;
        while (invalidationIsEnabledMessageCompanion != null) {
            int flutterError = invalidationIsEnabledMessageCompanion.getFlutterError();
            List<Invalidation> list = this.IEngagementSignalsCallbackDefault;
            int iIsEnabledMessage = ComposerKt.IsEnabledMessage(list, flutterError);
            if (iIsEnabledMessage >= 0) {
                list.remove(iIsEnabledMessage);
            }
            if (invalidationIsEnabledMessageCompanion.ColorUtils.ColorUtils(invalidationIsEnabledMessageCompanion.IsEnabledMessageCompanion)) {
                this.ITrustedWebActivityService.IsEnabledMessageCompanion(flutterError);
                int i6 = this.ITrustedWebActivityService.ColorUtils;
                IsEnabledMessageCompanion(i5, i6, i);
                this.IEngagementSignalsCallbackStubProxy = FlutterError(flutterError, i6, i, i2);
                this.Messages_gKt = ColorUtils(SlotTableKt.ArtificialStackFrames(this.ITrustedWebActivityService.WakelockPlusApi, i6), i, i3);
                this.IPostMessageService_Parcel = null;
                invalidationIsEnabledMessageCompanion.getColorUtils().ColorUtilsCompanion(this);
                this.IPostMessageService_Parcel = null;
                this.ITrustedWebActivityService.ColorUtilsCompanion(i);
                i5 = i6;
                z2 = true;
            } else {
                this.ICustomTabsServiceStub.IsEnabledMessageCompanion.add(invalidationIsEnabledMessageCompanion.getColorUtils());
                invalidationIsEnabledMessageCompanion.getColorUtils().ColorUtils();
                Stack<RecomposeScopeImpl> stack = this.ICustomTabsServiceStub;
                stack.IsEnabledMessageCompanion.remove(stack.IsEnabledMessageCompanion.size() - 1);
            }
            invalidationIsEnabledMessageCompanion = ComposerKt.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault, this.ITrustedWebActivityService.ColorUtils, iWakelockPlusApi);
        }
        if (z2) {
            IsEnabledMessageCompanion(i5, i, i);
            this.ITrustedWebActivityService.Messages_gKt();
            int iColorUtilsCompanion = ColorUtilsCompanion(i);
            this.IEngagementSignalsCallbackStubProxy = i2 + iColorUtilsCompanion;
            this.CoroutineDebuggingKt = i4 + iColorUtilsCompanion;
        } else {
            SlotReader slotReader = this.ITrustedWebActivityService;
            int i7 = slotReader.ToggleMessage;
            this.CoroutineDebuggingKt = i7 >= 0 ? SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(slotReader.WakelockPlusApi, i7) : 0;
            this.ITrustedWebActivityService.Messages_gKt();
        }
        this.Messages_gKt = i3;
        this.IEngagementSignalsCallback = z;
    }

    private final void IsEnabledMessageCompanion(int p0, int p1, int p2) {
        SlotReader slotReader = this.ITrustedWebActivityService;
        int iFlutterError = ComposerKt.FlutterError(slotReader, p0, p1, p2);
        while (p0 > 0 && p0 != iFlutterError) {
            if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, p0)) {
                this.FlutterError.ColorUtils();
            }
            p0 = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, p0);
        }
        ColorUtils(p1, iFlutterError);
    }

    private final void IsEnabledMessage(int p0, Object p1, Object p2) {
        if (p1 == null) {
            if (p2 != null && p0 == 207 && !Intrinsics.areEqual(p2, Composer.Companion.ColorUtils)) {
                this.Messages_gKt = p2.hashCode() ^ Integer.rotateLeft(this.Messages_gKt, 3);
                return;
            } else {
                this.Messages_gKt = p0 ^ Integer.rotateLeft(this.Messages_gKt, 3);
                return;
            }
        }
        if (p1 instanceof Enum) {
            this.Messages_gKt = ((Enum) p1).ordinal() ^ Integer.rotateLeft(this.Messages_gKt, 3);
        } else {
            this.Messages_gKt = p1.hashCode() ^ Integer.rotateLeft(this.Messages_gKt, 3);
        }
    }

    private final void IsEnabledMessageCompanion(int p0, Object p1, Object p2) {
        if (p1 == null) {
            if (p2 != null && p0 == 207 && !Intrinsics.areEqual(p2, Composer.Companion.ColorUtils)) {
                this.Messages_gKt = Integer.rotateRight(p2.hashCode() ^ this.Messages_gKt, 3);
                return;
            } else {
                this.Messages_gKt = Integer.rotateRight(p0 ^ this.Messages_gKt, 3);
                return;
            }
        }
        if (p1 instanceof Enum) {
            this.Messages_gKt = Integer.rotateRight(((Enum) p1).ordinal() ^ this.Messages_gKt, 3);
        } else {
            this.Messages_gKt = Integer.rotateRight(p1.hashCode() ^ this.Messages_gKt, 3);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final <V, T> void ColorUtilsCompanion(V p0, Function2<? super T, ? super V, Unit> p1) {
        Operations operations;
        Operations operations2;
        if (this.ICustomTabsCallbackStub) {
            Operations operations3 = this.ICustomTabsCallback_Parcel.ColorUtils;
            Operation.UpdateNode updateNode = Operation.UpdateNode.INSTANCE;
            operations3.IsEnabledMessageCompanion(updateNode);
            Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations3);
            Operation.UpdateNode updateNode2 = Operation.UpdateNode.INSTANCE;
            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
            Operation.UpdateNode updateNode3 = Operation.UpdateNode.INSTANCE;
            int iFlutterError = Operation.ObjectParameter.FlutterError(1);
            Intrinsics.checkNotNull(p1, "");
            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, iFlutterError, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(p1, 2));
            if (operations3.ToggleMessage == Operations.ColorUtils(updateNode.getColorUtilsCompanion()) && operations3.WakelockPlusApi == Operations.ColorUtils(updateNode.getIsEnabledMessage())) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int colorUtilsCompanion = updateNode.getColorUtilsCompanion();
            int i = 0;
            for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
                if (((1 << i2) & operations3.ToggleMessage) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(updateNode.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                    i++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            StringBuilder sb2 = new StringBuilder();
            int isEnabledMessage = updateNode.getIsEnabledMessage();
            int i3 = 0;
            int i4 = 0;
            while (i4 < isEnabledMessage) {
                if (((1 << i4) & operations3.WakelockPlusApi) != 0) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    operations2 = operations3;
                    sb2.append(updateNode.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                    i3++;
                } else {
                    operations2 = operations3;
                }
                i4++;
                operations3 = operations2;
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(updateNode);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i);
            sb3.append(" int arguments (");
            sb3.append(string);
            sb3.append(") and ");
            sb3.append(i3);
            sb3.append(" object arguments (");
            sb3.append(string2);
            sb3.append(").");
            throw new IllegalStateException(sb3.toString().toString());
        }
        ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
        composerChangeListWriter.IsEnabledMessage();
        Operations operations4 = composerChangeListWriter.IsEnabledMessage.ColorUtils;
        Operation.UpdateNode updateNode4 = Operation.UpdateNode.INSTANCE;
        operations4.IsEnabledMessageCompanion(updateNode4);
        Operations operationsColorUtilsCompanion2 = Operations.WriteScope.ColorUtilsCompanion(operations4);
        Operation.UpdateNode updateNode5 = Operation.UpdateNode.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(0), p0);
        Operation.UpdateNode updateNode6 = Operation.UpdateNode.INSTANCE;
        int iFlutterError2 = Operation.ObjectParameter.FlutterError(1);
        Intrinsics.checkNotNull(p1, "");
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, iFlutterError2, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(p1, 2));
        if (operations4.ToggleMessage == Operations.ColorUtils(updateNode4.getColorUtilsCompanion()) && operations4.WakelockPlusApi == Operations.ColorUtils(updateNode4.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int colorUtilsCompanion2 = updateNode4.getColorUtilsCompanion();
        int i5 = 0;
        for (int i6 = 0; i6 < colorUtilsCompanion2; i6++) {
            if (((1 << i6) & operations4.ToggleMessage) != 0) {
                if (i5 > 0) {
                    sb4.append(", ");
                }
                sb4.append(updateNode4.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i6)));
                i5++;
            }
        }
        String string3 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "");
        StringBuilder sb5 = new StringBuilder();
        int isEnabledMessage2 = updateNode4.getIsEnabledMessage();
        int i7 = 0;
        int i8 = 0;
        while (i8 < isEnabledMessage2) {
            if (((1 << i8) & operations4.WakelockPlusApi) != 0) {
                if (i5 > 0) {
                    sb5.append(", ");
                }
                operations = operations4;
                sb5.append(updateNode4.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i8)));
                i7++;
            } else {
                operations = operations4;
            }
            i8++;
            operations4 = operations;
        }
        String string4 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(updateNode4);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i5);
        sb6.append(" int arguments (");
        sb6.append(string3);
        sb6.append(") and ");
        sb6.append(i7);
        sb6.append(" object arguments (");
        sb6.append(string4);
        sb6.append(").");
        throw new IllegalStateException(sb6.toString().toString());
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionContext IsEnabledMessageCompanion() {
        Object obj = ComposerKt.WakelockPlusApiCompanion;
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(206, obj, GroupKind.Companion.FlutterError(), (Object) null);
        if (this.ICustomTabsCallbackStub) {
            SlotWriter.WakelockPlusApiCompanionExternalSyntheticLambda1(this.INotificationSideChannelStubProxy);
        }
        Object objIPostMessageService_Parcel = IPostMessageService_Parcel();
        CompositionContextHolder compositionContextHolder = objIPostMessageService_Parcel instanceof CompositionContextHolder ? (CompositionContextHolder) objIPostMessageService_Parcel : null;
        if (compositionContextHolder == null) {
            int i = this.Messages_gKt;
            boolean z = this._BOUNDARY;
            boolean z2 = this.ITrustedWebActivityService_Parcel;
            ControlledComposition wakelockPlusApiCompanion = getWakelockPlusApiCompanion();
            CompositionImpl compositionImpl = wakelockPlusApiCompanion instanceof CompositionImpl ? (CompositionImpl) wakelockPlusApiCompanion : null;
            CompositionContextHolder compositionContextHolder2 = new CompositionContextHolder(new CompositionContextImpl(i, z, z2, compositionImpl != null ? compositionImpl.getICustomTabsServiceDefault() : null));
            WakelockPlusApiCompanion(compositionContextHolder2);
            compositionContextHolder = compositionContextHolder2;
        }
        CompositionContextImpl isEnabledMessage = compositionContextHolder.getIsEnabledMessage();
        PersistentCompositionLocalMap persistentCompositionLocalMapColorUtils = this.IPostMessageService_Parcel;
        if (persistentCompositionLocalMapColorUtils == null) {
            persistentCompositionLocalMapColorUtils = ColorUtils(this.ITrustedWebActivityService.ToggleMessage);
        }
        isEnabledMessage.ColorUtilsCompanion(persistentCompositionLocalMapColorUtils);
        ColorUtilsCompanion(false);
        return compositionContextHolder.getIsEnabledMessage();
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void ColorUtils(boolean p0) {
        if (this.CoroutineDebuggingKt != 0) {
            ComposerKt.IsEnabledMessage("No nodes can be emitted before calling dactivateToEndGroup".toString());
            throw new KotlinNothingValueException();
        }
        if (this.ICustomTabsCallbackStub) {
            return;
        }
        if (!p0) {
            IPostMessageServiceStub();
            return;
        }
        int i = this.ITrustedWebActivityService.ColorUtils;
        int i2 = this.ITrustedWebActivityService.IsEnabledMessageCompanion;
        ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
        composerChangeListWriter.FlutterError(false);
        composerChangeListWriter.IsEnabledMessage.ColorUtils.ColorUtils(Operation.DeactivateCurrentGroup.INSTANCE);
        ComposerKt.IsEnabledMessage(this.IEngagementSignalsCallbackDefault, i, i2);
        this.ITrustedWebActivityService.Messages_gKt();
    }

    @Override // androidx.compose.runtime.Composer
    public final void ArtificialStackFrames() {
        if (this.ITrustedWebActivityServiceStub && this.ITrustedWebActivityService.ToggleMessage == this.ITrustedWebActivityServiceStubProxy) {
            this.ITrustedWebActivityServiceStubProxy = -1;
            this.ITrustedWebActivityServiceStub = false;
        }
        ColorUtilsCompanion(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean ICustomTabsServiceDefault() {
        RecomposeScopeImpl recomposeScopeImplIEngagementSignalsCallback_Parcel;
        return (this.ICustomTabsCallbackStub || this.ITrustedWebActivityServiceStub || this.ITrustedWebActivityCallbackStubProxy || (recomposeScopeImplIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel()) == null || (recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError & 8) != 0 || this.ICustomTabsCallbackDefault) ? false : true;
    }

    private Object IPostMessageService_Parcel() {
        if (this.ICustomTabsCallbackStub) {
            if (!this.IPostMessageServiceDefault) {
                return Composer.Companion.ColorUtils;
            }
            ComposerKt.IsEnabledMessage("A call to createNode(), emitNode() or useNode() expected".toString());
            throw new KotlinNothingValueException();
        }
        Object objIsEnabledMessageCompanion = this.ITrustedWebActivityService.IsEnabledMessageCompanion();
        return (!this.ITrustedWebActivityServiceStub || (objIsEnabledMessageCompanion instanceof ReusableRememberObserver)) ? objIsEnabledMessageCompanion : Composer.Companion.ColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090 A[EDGE_INSN: B:76:0x0090->B:31:0x0090 BREAK  A[LOOP:0: B:18:0x0048->B:30:0x008c], EDGE_INSN: B:77:0x0090->B:31:0x0090 BREAK  A[LOOP:0: B:18:0x0048->B:30:0x008c]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.ScopeUpdateScope WakelockPlusApiCompanionExternalSyntheticLambda1() {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1():androidx.compose.runtime.ScopeUpdateScope");
    }

    @Override // androidx.compose.runtime.Composer
    public final Object ICustomTabsCallback_Parcel() {
        if (this.ICustomTabsCallbackStub) {
            if (!this.IPostMessageServiceDefault) {
                return Composer.Companion.ColorUtils;
            }
            ComposerKt.IsEnabledMessage("A call to createNode(), emitNode() or useNode() expected".toString());
            throw new KotlinNothingValueException();
        }
        Object objIsEnabledMessageCompanion = this.ITrustedWebActivityService.IsEnabledMessageCompanion();
        if (!this.ITrustedWebActivityServiceStub || (objIsEnabledMessageCompanion instanceof ReusableRememberObserver)) {
            return objIsEnabledMessageCompanion instanceof RememberObserverHolder ? ((RememberObserverHolder) objIsEnabledMessageCompanion).IsEnabledMessage : objIsEnabledMessageCompanion;
        }
        return Composer.Companion.ColorUtils;
    }

    public final RecomposeScopeImpl IEngagementSignalsCallback_Parcel() {
        Stack<RecomposeScopeImpl> stack = this.ICustomTabsServiceStub;
        if (this.ToggleMessageCompanion == 0 && (!stack.IsEnabledMessageCompanion.isEmpty())) {
            return stack.IsEnabledMessageCompanion.get(stack.IsEnabledMessageCompanion.size() - 1);
        }
        return null;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void IsEnabledMessageCompanion(String p0) {
        if (this.ICustomTabsCallbackStub && this.ITrustedWebActivityService_Parcel) {
            SlotWriter slotWriter = this.INotificationSideChannelStubProxy;
            if (slotWriter.WakelockPlusApiCodec > 0) {
                int i = slotWriter.WakelockPlusApiCompanioncodec2;
                HashMap<Anchor, GroupSourceInformation> map = slotWriter._CREATION;
                if (map == null) {
                    map = new HashMap<>();
                }
                slotWriter._CREATION = map;
                HashMap<Anchor, GroupSourceInformation> map2 = map;
                Anchor anchorIsEnabledMessage = slotWriter.IsEnabledMessage(i);
                GroupSourceInformation groupSourceInformation = map2.get(anchorIsEnabledMessage);
                if (groupSourceInformation == null) {
                    groupSourceInformation = new GroupSourceInformation(0, p0);
                    if (p0 == null) {
                        int i2 = slotWriter.IsEnabledMessage;
                        for (int iWakelockPlusApi = i + 1; iWakelockPlusApi < i2; iWakelockPlusApi += SlotTableKt.WakelockPlusApi(slotWriter.ToggleMessageCompanion, iWakelockPlusApi)) {
                            groupSourceInformation.IsEnabledMessage(slotWriter, iWakelockPlusApi);
                        }
                    }
                    map2.put(anchorIsEnabledMessage, groupSourceInformation);
                }
            }
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void ColorUtils(Object obj) {
        SlotReader slotReader;
        int i;
        if (!this.ICustomTabsCallbackStub && (i = (slotReader = this.ITrustedWebActivityService).ColorUtils) < slotReader.IsEnabledMessageCompanion && SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(slotReader.WakelockPlusApi, i) == 207 && !Intrinsics.areEqual(this.ITrustedWebActivityService.ColorUtilsCompanion(), obj) && this.ITrustedWebActivityServiceStubProxy < 0) {
            this.ITrustedWebActivityServiceStubProxy = this.ITrustedWebActivityService.ColorUtils;
            this.ITrustedWebActivityServiceStub = true;
        }
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(207, (Object) null, GroupKind.Companion.FlutterError(), obj);
    }

    public final boolean ColorUtils(RecomposeScopeImpl p0, Object p1) {
        Anchor anchor = p0.IsEnabledMessage;
        if (anchor == null) {
            return false;
        }
        int iColorUtils = this.ITrustedWebActivityService.getWakelockPlusApiCodec().ColorUtils(anchor);
        if (!this.IEngagementSignalsCallback || iColorUtils < this.ITrustedWebActivityService.ColorUtils) {
            return false;
        }
        ComposerKt.ColorUtilsCompanion(this.IEngagementSignalsCallbackDefault, iColorUtils, p0, p1);
        return true;
    }

    private void WakelockPlusApiCompanion(Object p0) {
        if (this.ICustomTabsCallbackStub) {
            SlotWriter slotWriter = this.INotificationSideChannelStubProxy;
            slotWriter.WakelockPlusApi();
            slotWriter.ColorUtils(p0);
        } else {
            SlotReader slotReader = this.ITrustedWebActivityService;
            int iICustomTabsCallback = slotReader.ColorUtilsCompanion - SlotTableKt.ICustomTabsCallback(slotReader.WakelockPlusApi, slotReader.ToggleMessage);
            ComposerChangeListWriter composerChangeListWriter = this.FlutterError;
            composerChangeListWriter.FlutterError(true);
            composerChangeListWriter.IsEnabledMessage.FlutterError(p0, iICustomTabsCallback - 1);
        }
    }

    final int ColorUtilsCompanion(int p0) {
        int i;
        if (p0 >= 0) {
            int[] iArr = this.IEngagementSignalsCallback_Parcel;
            return (iArr == null || (i = iArr[p0]) < 0) ? SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityService.WakelockPlusApi, p0) : i;
        }
        MutableIntIntMap mutableIntIntMap = this.IPostMessageService;
        if (mutableIntIntMap == null || mutableIntIntMap.ColorUtilsCompanion(p0) < 0) {
            return 0;
        }
        return mutableIntIntMap.ColorUtils(p0);
    }

    final void IsEnabledMessage(final MovableContent<Object> p0, PersistentCompositionLocalMap p1, final Object p2, boolean p3) {
        GroupKind.Companion companion = GroupKind.INSTANCE;
        IsEnabledMessageCompanion(126665345, p0, GroupKind.Companion.FlutterError(), (Object) null);
        IPostMessageService_Parcel();
        WakelockPlusApiCompanion(p2);
        int i = this.Messages_gKt;
        try {
            this.Messages_gKt = 126665345;
            if (this.ICustomTabsCallbackStub) {
                SlotWriter.WakelockPlusApiCompanionExternalSyntheticLambda1(this.INotificationSideChannelStubProxy);
            }
            boolean z = (this.ICustomTabsCallbackStub || Intrinsics.areEqual(this.ITrustedWebActivityService.ColorUtilsCompanion(), p1)) ? false : true;
            if (z) {
                ColorUtilsCompanion(p1);
            }
            Object obj = ComposerKt.IsEnabledMessageCompanion;
            GroupKind.Companion companion2 = GroupKind.INSTANCE;
            IsEnabledMessageCompanion(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER, obj, GroupKind.Companion.FlutterError(), p1);
            this.IPostMessageService_Parcel = null;
            if (this.ICustomTabsCallbackStub && !p3) {
                this.INotificationSideChannel_Parcel = true;
                SlotWriter slotWriter = this.INotificationSideChannelStubProxy;
                int i2 = slotWriter.WakelockPlusApiCompanioncodec2;
                int[] iArr = slotWriter.ToggleMessageCompanion;
                if (i2 >= slotWriter.WakelockPlusApiCompanion) {
                    i2 += slotWriter.ToggleMessage;
                }
                int iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(iArr, i2);
                if (iArtificialStackFrames <= -2) {
                    iArtificialStackFrames = ((slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage) + iArtificialStackFrames + 2;
                }
                this.IPostMessageServiceStub.FlutterError(new MovableContentStateReference(p0, p2, getWakelockPlusApiCompanion(), this.ICustomTabsServiceDefault, slotWriter.IsEnabledMessage(iArtificialStackFrames), CollectionsKt.emptyList(), IEngagementSignalsCallbackStub()));
            } else {
                boolean z2 = this.ITrustedWebActivityCallbackStubProxy;
                this.ITrustedWebActivityCallbackStubProxy = z;
                ActualJvm_jvmKt.FlutterError(this, ComposableLambdaKt.FlutterError(316014703, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.ComposerImpl$invokeMovableContentLambda$1
                    public final void IsEnabledMessage(Composer composer, int i3) {
                        if ((i3 & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                            composer.ICustomTabsCallbackStub();
                        } else {
                            p0.IsEnabledMessage().invoke(p2, composer, 8);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        IsEnabledMessage(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }
                }));
                this.ITrustedWebActivityCallbackStubProxy = z2;
            }
        } finally {
            ColorUtilsCompanion(false);
            this.IPostMessageService_Parcel = null;
            this.Messages_gKt = i;
            ColorUtilsCompanion(false);
        }
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void ColorUtilsCompanion() {
        ColorUtilsCompanion(false);
        RecomposeScopeImpl recomposeScopeImplIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel();
        if (recomposeScopeImplIEngagementSignalsCallback_Parcel == null || (recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError & 1) == 0) {
            return;
        }
        recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError |= 2;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void WakelockPlusApi() {
        ColorUtilsCompanion(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void ToggleMessage() {
        ColorUtilsCompanion(false);
        ColorUtilsCompanion(false);
        IntStack intStack = this.ITrustedWebActivityServiceDefault;
        int[] iArr = intStack.IsEnabledMessageCompanion;
        int i = intStack.ColorUtilsCompanion - 1;
        intStack.ColorUtilsCompanion = i;
        this.ITrustedWebActivityCallbackStubProxy = iArr[i] != 0;
        this.IPostMessageService_Parcel = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void WakelockPlusApiCompanion() {
        ColorUtilsCompanion(false);
        ColorUtilsCompanion(false);
        IntStack intStack = this.ITrustedWebActivityServiceDefault;
        int[] iArr = intStack.IsEnabledMessageCompanion;
        int i = intStack.ColorUtilsCompanion - 1;
        intStack.ColorUtilsCompanion = i;
        this.ITrustedWebActivityCallbackStubProxy = iArr[i] != 0;
        this.IPostMessageService_Parcel = null;
    }

    @Override // androidx.compose.runtime.Composer
    @ComposeCompilerApi
    public final void Messages_gKt() {
        ColorUtilsCompanion(false);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from getter */
    public final boolean getICustomTabsCallbackStub() {
        return this.ICustomTabsCallbackStub;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: IPostMessageService, reason: from getter */
    public final ControlledComposition getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.runtime.Composer
    public final Applier<?> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.runtime.Composer
    public final void IsEnabledMessage() {
        this.ITrustedWebActivityServiceStub = this.ITrustedWebActivityServiceStubProxy >= 0;
    }

    @Override // androidx.compose.runtime.Composer
    public final void FlutterError() {
        this.ITrustedWebActivityServiceStub = false;
    }

    @Override // androidx.compose.runtime.Composer
    public final void ColorUtils() {
        this._BOUNDARY = true;
        this.ITrustedWebActivityService_Parcel = true;
    }
}
