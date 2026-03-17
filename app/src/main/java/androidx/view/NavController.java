package androidx.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.TaskStackBuilder;
import androidx.core.os.BundleKt;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.NavBackStackEntry;
import androidx.view.NavControllerViewModel;
import androidx.view.NavDeepLinkBuilder;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import androidx.view.NavOptions;
import androidx.view.Navigator;
import androidx.view.NavigatorProvider;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.ViewModelStore;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 Å\u00012\u00020\u0001:\u0006Å\u0001Æ\u0001Ç\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010p\u001a\u00020\u00162\u0006\u0010q\u001a\u0002022\b\u0010r\u001a\u0004\u0018\u00010\\2\u0006\u0010\u0015\u001a\u00020\u00072\u000e\b\u0002\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002J\u0010\u0010t\u001a\u00020\u00162\u0006\u0010u\u001a\u00020cH\u0016J\u0012\u0010v\u001a\u0002062\b\b\u0001\u0010w\u001a\u00020\u001fH\u0007J\u0010\u0010v\u001a\u0002062\u0006\u0010x\u001a\u00020 H\u0007J\u0012\u0010y\u001a\u0002062\b\b\u0001\u0010w\u001a\u00020\u001fH\u0003J\b\u0010z\u001a\u00020{H\u0016J\b\u0010|\u001a\u000206H\u0002J\u0010\u0010}\u001a\u00020\u00162\u0006\u0010~\u001a\u000206H\u0017J\u0014\u0010\u007f\u001a\u0004\u0018\u0001022\b\b\u0001\u0010w\u001a\u00020\u001fH\u0007J\u0013\u0010\u007f\u001a\u0004\u0018\u0001022\u0007\u0010\u0080\u0001\u001a\u00020 H\u0007J\u0015\u0010\u0081\u0001\u001a\u0004\u0018\u00010 2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0002J\u0013\u0010\u0084\u0001\u001a\u00020\u00072\b\b\u0001\u0010w\u001a\u00020\u001fH\u0016J\u000f\u0010\u0084\u0001\u001a\u00020\u00072\u0006\u0010x\u001a\u00020 J\u0015\u0010\u0085\u0001\u001a\u00030\u0086\u00012\t\b\u0001\u0010\u0087\u0001\u001a\u00020\u001fH\u0016J\u0015\u0010\u0088\u0001\u001a\u0002062\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0017J \u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000f\u0010\u008c\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0018H\u0002J\u001b\u0010\u008d\u0001\u001a\u00020\u00162\u0007\u0010\u008e\u0001\u001a\u00020\u00072\u0007\u0010\u008f\u0001\u001a\u00020\u0007H\u0002J\u0013\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0082\u0001\u001a\u00030\u0091\u0001H\u0017J\u001f\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0082\u0001\u001a\u00030\u0091\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0017J+\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0082\u0001\u001a\u00030\u0091\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0017J\u0013\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0017J\u001f\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0017J+\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0017J4\u0010\u0090\u0001\u001a\u00020\u00162\u0006\u0010q\u001a\u0002022\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\\2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0003J\u0013\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0017J\u001f\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0017J\u001d\u0010\u0090\u0001\u001a\u00020\u00162\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0017J\u0014\u0010\u0090\u0001\u001a\u00020\u00162\t\b\u0001\u0010\u009b\u0001\u001a\u00020\u001fH\u0017J\u001f\u0010\u0090\u0001\u001a\u00020\u00162\t\b\u0001\u0010\u009b\u0001\u001a\u00020\u001f2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\\H\u0017J+\u0010\u0090\u0001\u001a\u00020\u00162\t\b\u0001\u0010\u009b\u0001\u001a\u00020\u001f2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\\2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0017J7\u0010\u0090\u0001\u001a\u00020\u00162\t\b\u0001\u0010\u009b\u0001\u001a\u00020\u001f2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\\2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0017J-\u0010\u0090\u0001\u001a\u00020\u00162\u0006\u0010x\u001a\u00020 2\f\b\u0002\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\f\b\u0002\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0007J+\u0010\u0090\u0001\u001a\u00020\u00162\u0006\u0010x\u001a\u00020 2\u001a\u0010\u009c\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u009d\u0001\u0012\u0004\u0012\u00020\u00160\u0012¢\u0006\u0003\b\u009e\u0001J\t\u0010\u009f\u0001\u001a\u000206H\u0017J\u0014\u0010 \u0001\u001a\u00020\u00162\t\u0010¡\u0001\u001a\u0004\u0018\u00010\\H\u0003J\t\u0010¢\u0001\u001a\u000206H\u0017J\u001c\u0010¢\u0001\u001a\u0002062\b\b\u0001\u0010w\u001a\u00020\u001f2\u0007\u0010£\u0001\u001a\u000206H\u0017J%\u0010¢\u0001\u001a\u0002062\b\b\u0001\u0010w\u001a\u00020\u001f2\u0007\u0010£\u0001\u001a\u0002062\u0007\u0010¤\u0001\u001a\u000206H\u0017J%\u0010¢\u0001\u001a\u0002062\u0006\u0010x\u001a\u00020 2\u0007\u0010£\u0001\u001a\u0002062\t\b\u0002\u0010¤\u0001\u001a\u000206H\u0007J'\u0010¥\u0001\u001a\u00020\u00162\u0006\u0010g\u001a\u00020\u00072\u000e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160§\u0001H\u0000¢\u0006\u0003\b¨\u0001J'\u0010©\u0001\u001a\u0002062\b\b\u0001\u0010w\u001a\u00020\u001f2\u0007\u0010£\u0001\u001a\u0002062\t\b\u0002\u0010¤\u0001\u001a\u000206H\u0003J-\u0010ª\u0001\u001a\u00020\u00162\u0006\u0010g\u001a\u00020\u00072\t\b\u0002\u0010¤\u0001\u001a\u0002062\u000f\b\u0002\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H\u0002J\u0015\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0000¢\u0006\u0003\b\u00ad\u0001J\u0011\u0010®\u0001\u001a\u00020\u00162\u0006\u0010u\u001a\u00020cH\u0016J\u0014\u0010¯\u0001\u001a\u00020\u00162\t\u0010°\u0001\u001a\u0004\u0018\u00010\\H\u0017J5\u0010±\u0001\u001a\u0002062\u0007\u0010²\u0001\u001a\u00020\u001f2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\\2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0002J\u000b\u0010¤\u0001\u001a\u0004\u0018\u00010\\H\u0017J\u001b\u0010@\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\t2\t\u0010¡\u0001\u001a\u0004\u0018\u00010\\H\u0017J\u0013\u0010@\u001a\u00020\u00162\t\b\u0001\u0010³\u0001\u001a\u00020\u001fH\u0017J\u001e\u0010@\u001a\u00020\u00162\t\b\u0001\u0010³\u0001\u001a\u00020\u001f2\t\u0010¡\u0001\u001a\u0004\u0018\u00010\\H\u0017J\u0012\u0010´\u0001\u001a\u00020\u00162\u0007\u0010µ\u0001\u001a\u00020MH\u0017J\u0012\u0010¶\u0001\u001a\u00020\u00162\u0007\u0010·\u0001\u001a\u00020`H\u0017J\u0013\u0010¸\u0001\u001a\u00020\u00162\b\u0010¹\u0001\u001a\u00030º\u0001H\u0017J\t\u0010»\u0001\u001a\u000206H\u0002J\t\u0010¼\u0001\u001a\u000206H\u0002J\u001a\u0010½\u0001\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u008e\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b¾\u0001J\u000f\u0010¿\u0001\u001a\u00020\u0016H\u0000¢\u0006\u0003\bÀ\u0001J\t\u0010Á\u0001\u001a\u00020\u0016H\u0002J\u0018\u0010\u007f\u001a\u0004\u0018\u000102*\u0002022\b\b\u0001\u0010w\u001a\u00020\u001fH\u0002Jb\u0010Â\u0001\u001a\u00020\u0016*\n\u0012\u0006\b\u0001\u0012\u0002020Y2\r\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00012$\b\u0002\u0010Ä\u0001\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0002JL\u0010©\u0001\u001a\u00020\u0016*\n\u0012\u0006\b\u0001\u0012\u0002020Y2\u0006\u0010g\u001a\u00020\u00072\u0007\u0010¤\u0001\u001a\u0002062$\b\u0002\u0010Ä\u0001\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(g\u0012\u0004\u0012\u00020\u00160\u0012H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188WX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00180\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$X\u0082\u000e¢\u0006\u0004\n\u0002\u0010&R\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0016\u00101\u001a\u0004\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u000e\u0010:\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002060\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010=\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010B\u001a\u00020C8@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010N\u001a\u00020I8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bO\u0010PR$\u0010S\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u000b8V@WX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR&\u0010X\u001a\u001a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002020Y\u0012\b\u0012\u00060ZR\u00020\u00000\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020c0bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(g\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010h\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010,R\u0010\u0010j\u001a\u0004\u0018\u00010kX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0m¢\u0006\b\n\u0000\u001a\u0004\bn\u0010o¨\u0006È\u0001"}, d2 = {"Landroidx/navigation/NavController;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "_currentBackStackEntryFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Landroidx/navigation/NavBackStackEntry;", "_graph", "Landroidx/navigation/NavGraph;", "_navigatorProvider", "Landroidx/navigation/NavigatorProvider;", "_visibleEntries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "activity", "Landroid/app/Activity;", "addToBackStackHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "backStackEntry", "", "backQueue", "Lkotlin/collections/ArrayDeque;", "getBackQueue", "()Lkotlin/collections/ArrayDeque;", "backStackEntriesToDispatch", "", "backStackMap", "", "", "", "backStackStates", "Landroidx/navigation/NavBackStackEntryState;", "backStackToRestore", "", "Landroid/os/Parcelable;", "[Landroid/os/Parcelable;", "childToParentEntries", "getContext", "()Landroid/content/Context;", "currentBackStackEntry", "getCurrentBackStackEntry", "()Landroidx/navigation/NavBackStackEntry;", "currentBackStackEntryFlow", "Lkotlinx/coroutines/flow/Flow;", "getCurrentBackStackEntryFlow", "()Lkotlinx/coroutines/flow/Flow;", "currentDestination", "Landroidx/navigation/NavDestination;", "getCurrentDestination", "()Landroidx/navigation/NavDestination;", "deepLinkHandled", "", "destinationCountOnBackStack", "getDestinationCountOnBackStack", "()I", "dispatchReentrantCount", "enableOnBackPressedCallback", "entrySavedState", "graph", "getGraph", "()Landroidx/navigation/NavGraph;", "setGraph", "(Landroidx/navigation/NavGraph;)V", "hostLifecycleState", "Landroidx/lifecycle/Lifecycle$State;", "getHostLifecycleState$navigation_runtime_release", "()Landroidx/lifecycle/Lifecycle$State;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/Lifecycle$State;)V", "inflater", "Landroidx/navigation/NavInflater;", "lifecycleObserver", "Landroidx/lifecycle/LifecycleObserver;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "navInflater", "getNavInflater", "()Landroidx/navigation/NavInflater;", "navInflater$delegate", "Lkotlin/Lazy;", "navigatorProvider", "getNavigatorProvider", "()Landroidx/navigation/NavigatorProvider;", "setNavigatorProvider", "(Landroidx/navigation/NavigatorProvider;)V", "navigatorState", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavController$NavControllerNavigatorState;", "navigatorStateToRestore", "Landroid/os/Bundle;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "onBackPressedDispatcher", "Landroidx/activity/OnBackPressedDispatcher;", "onDestinationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "parentToChildCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "popFromBackStackHandler", "popUpTo", "previousBackStackEntry", "getPreviousBackStackEntry", "viewModel", "Landroidx/navigation/NavControllerViewModel;", "visibleEntries", "Lkotlinx/coroutines/flow/StateFlow;", "getVisibleEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "addEntryToBackStack", "node", "finalArgs", "restoredEntries", "addOnDestinationChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "clearBackStack", "destinationId", "route", "clearBackStackInternal", "createDeepLink", "Landroidx/navigation/NavDeepLinkBuilder;", "dispatchOnDestinationChanged", "enableOnBackPressed", "enabled", "findDestination", "destinationRoute", "findInvalidDestinationDisplayNameInDeepLink", "deepLink", "", "getBackStackEntry", "getViewModelStoreOwner", "Landroidx/lifecycle/ViewModelStoreOwner;", "navGraphId", "handleDeepLink", "intent", "Landroid/content/Intent;", "instantiateBackStack", "backStackState", "linkChildToParent", "child", "parent", "navigate", "Landroid/net/Uri;", "navOptions", "Landroidx/navigation/NavOptions;", "navigatorExtras", "Landroidx/navigation/Navigator$Extras;", "request", "Landroidx/navigation/NavDeepLinkRequest;", "args", "directions", "Landroidx/navigation/NavDirections;", "resId", "builder", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "navigateUp", "onGraphCreated", "startDestinationArgs", "popBackStack", "inclusive", "saveState", "popBackStackFromNavigator", "onComplete", "Lkotlin/Function0;", "popBackStackFromNavigator$navigation_runtime_release", "popBackStackInternal", "popEntryFromBackStack", "savedState", "populateVisibleEntries", "populateVisibleEntries$navigation_runtime_release", "removeOnDestinationChangedListener", "restoreState", "navState", "restoreStateInternal", "id", "graphResId", "setLifecycleOwner", "owner", "setOnBackPressedDispatcher", "dispatcher", "setViewModelStore", "viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "tryRelaunchUpToExplicitStack", "tryRelaunchUpToGeneratedStack", "unlinkChildFromParent", "unlinkChildFromParent$navigation_runtime_release", "updateBackStackLifecycle", "updateBackStackLifecycle$navigation_runtime_release", "updateOnBackPressedCallbackEnabled", "navigateInternal", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "handler", "Companion", "NavControllerNavigatorState", "OnDestinationChangedListener", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavController {
    public static final Companion FlutterError = new Companion(null);
    private static boolean WakelockPlusApiCodec = true;
    public final CopyOnWriteArrayList<OnDestinationChangedListener> ArtificialStackFrames;
    public final Map<String, ArrayDeque<NavBackStackEntryState>> ColorUtils;
    public final Map<Integer, String> ColorUtilsCompanion;
    private Function1<? super NavBackStackEntry, Unit> CoroutineDebuggingKt;
    private final MutableStateFlow<List<NavBackStackEntry>> ICustomTabsCallback;
    private final ArrayDeque<NavBackStackEntry> ICustomTabsCallbackDefault;
    private final Map<NavBackStackEntry, NavBackStackEntry> ICustomTabsCallbackStub;
    private final List<NavBackStackEntry> ICustomTabsCallbackStubProxy;
    private final Flow<NavBackStackEntry> ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private final Map<NavBackStackEntry, Boolean> ICustomTabsServiceDefault;
    private NavInflater ICustomTabsServiceStub;
    private final Lazy ICustomTabsServiceStubProxy;
    private final Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> ICustomTabsService_Parcel;
    private final LifecycleObserver IEngagementSignalsCallback;
    private OnBackPressedDispatcher IEngagementSignalsCallbackDefault;
    private final StateFlow<List<NavBackStackEntry>> IEngagementSignalsCallbackStub;
    private NavControllerViewModel IEngagementSignalsCallbackStubProxy;
    private Function1<? super NavBackStackEntry, Unit> IEngagementSignalsCallback_Parcel;
    private final Map<NavBackStackEntry, AtomicInteger> IPostMessageService;
    public Parcelable[] IsEnabledMessage;
    public NavigatorProvider IsEnabledMessageCompanion;
    LifecycleOwner Messages_gKt;
    boolean ToggleMessage;
    public boolean ToggleMessageCompanion;
    Lifecycle.State WakelockPlusApi;
    public final Context WakelockPlusApiCompanion;
    public Bundle WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final MutableSharedFlow<NavBackStackEntry> WakelockPlusApiCompanionExternalSyntheticLambda1;
    final OnBackPressedCallback WakelockPlusApiCompanioncodec2;
    private Activity _BOUNDARY;
    private NavGraph _CREATION;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/navigation/NavController$OnDestinationChangedListener;", "", "Landroidx/navigation/NavController;", "p0", "Landroidx/navigation/NavDestination;", "p1", "Landroid/os/Bundle;", "p2", "", "IsEnabledMessage", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnDestinationChangedListener {
        void IsEnabledMessage(NavController p0, NavDestination p1, Bundle p2);
    }

    public NavController(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "");
        this.WakelockPlusApiCompanion = context;
        Iterator it = SequencesKt.generateSequence(context, new Function1<Context, Context>() { // from class: androidx.navigation.NavController$activity$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Context invoke(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this._BOUNDARY = (Activity) next;
        this.ICustomTabsCallbackDefault = new ArrayDeque<>();
        MutableStateFlow<List<NavBackStackEntry>> mutableStateFlowIsEnabledMessage = StateFlowKt.IsEnabledMessage(CollectionsKt.emptyList());
        this.ICustomTabsCallback = mutableStateFlowIsEnabledMessage;
        this.IEngagementSignalsCallbackStub = FlowKt.IsEnabledMessage((MutableStateFlow) mutableStateFlowIsEnabledMessage);
        this.ICustomTabsCallbackStub = new LinkedHashMap();
        this.IPostMessageService = new LinkedHashMap();
        this.ColorUtilsCompanion = new LinkedHashMap();
        this.ColorUtils = new LinkedHashMap();
        this.ArtificialStackFrames = new CopyOnWriteArrayList<>();
        this.WakelockPlusApi = Lifecycle.State.INITIALIZED;
        this.IEngagementSignalsCallback = new LifecycleEventObserver() { // from class: androidx.navigation.NavController$$ExternalSyntheticLambda0
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                NavController.IsEnabledMessage(this.IsEnabledMessageCompanion, lifecycleOwner, event);
            }
        };
        this.WakelockPlusApiCompanioncodec2 = new OnBackPressedCallback() { // from class: androidx.navigation.NavController$onBackPressedCallback$1
            {
                super(false);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                this.IsEnabledMessage.Messages_gKt();
            }
        };
        this.ToggleMessage = true;
        this.IsEnabledMessageCompanion = new NavigatorProvider();
        this.ICustomTabsService_Parcel = new LinkedHashMap();
        this.ICustomTabsServiceDefault = new LinkedHashMap();
        NavigatorProvider navigatorProvider = this.IsEnabledMessageCompanion;
        NavGraphNavigator navGraphNavigator = new NavGraphNavigator(this.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter(navGraphNavigator, "");
        NavigatorProvider.Companion companion = NavigatorProvider.INSTANCE;
        navigatorProvider.ColorUtilsCompanion(NavigatorProvider.Companion.IsEnabledMessageCompanion(navGraphNavigator.getClass()), navGraphNavigator);
        NavigatorProvider navigatorProvider2 = this.IsEnabledMessageCompanion;
        ActivityNavigator activityNavigator = new ActivityNavigator(this.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullParameter(activityNavigator, "");
        NavigatorProvider.Companion companion2 = NavigatorProvider.INSTANCE;
        navigatorProvider2.ColorUtilsCompanion(NavigatorProvider.Companion.IsEnabledMessageCompanion(activityNavigator.getClass()), activityNavigator);
        this.ICustomTabsCallbackStubProxy = new ArrayList();
        this.ICustomTabsServiceStubProxy = LazyKt.lazy(new Function0<NavInflater>() { // from class: androidx.navigation.NavController$navInflater$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final NavInflater invoke() {
                NavInflater navInflater = this.ColorUtilsCompanion.ICustomTabsServiceStub;
                return navInflater == null ? new NavInflater(this.ColorUtilsCompanion.getWakelockPlusApiCompanion(), this.ColorUtilsCompanion.IsEnabledMessageCompanion) : navInflater;
            }

            {
                super(0);
            }
        });
        MutableSharedFlow<NavBackStackEntry> mutableSharedFlowFlutterError = SharedFlowKt.FlutterError(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mutableSharedFlowFlutterError;
        this.ICustomTabsCallback_Parcel = FlowKt.IsEnabledMessageCompanion((MutableSharedFlow) mutableSharedFlowFlutterError);
    }

    public final NavGraph ToggleMessage() {
        NavGraph navGraph = this._CREATION;
        if (navGraph == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        if (navGraph != null) {
            return navGraph;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavGraph");
    }

    private final void IsEnabledMessageCompanion(NavBackStackEntry navBackStackEntry, NavBackStackEntry navBackStackEntry2) {
        this.ICustomTabsCallbackStub.put(navBackStackEntry, navBackStackEntry2);
        if (this.IPostMessageService.get(navBackStackEntry2) == null) {
            this.IPostMessageService.put(navBackStackEntry2, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.IPostMessageService.get(navBackStackEntry2);
        Intrinsics.checkNotNull(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    public final NavBackStackEntry IsEnabledMessage(NavBackStackEntry navBackStackEntry) {
        Intrinsics.checkNotNullParameter(navBackStackEntry, "");
        NavBackStackEntry navBackStackEntryRemove = this.ICustomTabsCallbackStub.remove(navBackStackEntry);
        if (navBackStackEntryRemove == null) {
            return null;
        }
        AtomicInteger atomicInteger = this.IPostMessageService.get(navBackStackEntryRemove);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = this.ICustomTabsService_Parcel.get(this.IsEnabledMessageCompanion.IsEnabledMessage(navBackStackEntryRemove.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.ColorUtils(navBackStackEntryRemove);
            }
            this.IPostMessageService.remove(navBackStackEntryRemove);
        }
        return navBackStackEntryRemove;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\nR\u0019\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0012"}, d2 = {"Landroidx/navigation/NavController$NavControllerNavigatorState;", "Landroidx/navigation/NavigatorState;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "p0", "<init>", "(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;)V", "Landroidx/navigation/NavBackStackEntry;", "", "IsEnabledMessageCompanion", "(Landroidx/navigation/NavBackStackEntry;)V", "Landroid/os/Bundle;", "p1", "IsEnabledMessage", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry;", "ColorUtils", "", "(Landroidx/navigation/NavBackStackEntry;Z)V", "Landroidx/navigation/Navigator;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
    final class NavControllerNavigatorState extends NavigatorState {
        final /* synthetic */ NavController ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Navigator<? extends NavDestination> FlutterError;

        public NavControllerNavigatorState(NavController navController, Navigator<? extends NavDestination> navigator) {
            Intrinsics.checkNotNullParameter(navigator, "");
            this.ColorUtils = navController;
            this.FlutterError = navigator;
        }

        @Override // androidx.view.NavigatorState
        public final void IsEnabledMessage(NavBackStackEntry p0) {
            NavControllerNavigatorState navControllerNavigatorState = this;
            while (true) {
                Intrinsics.checkNotNullParameter(p0, "");
                Navigator navigatorIsEnabledMessage = navControllerNavigatorState.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessage(p0.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0());
                if (Intrinsics.areEqual(navigatorIsEnabledMessage, navControllerNavigatorState.FlutterError)) {
                    Function1 function1 = navControllerNavigatorState.ColorUtils.CoroutineDebuggingKt;
                    if (function1 != null) {
                        function1.invoke(p0);
                        Intrinsics.checkNotNullParameter(p0, "");
                        super.IsEnabledMessage(p0);
                        return;
                    }
                    NavDestination navDestination = p0.ColorUtilsCompanion;
                    return;
                }
                Object obj = navControllerNavigatorState.ColorUtils.ICustomTabsService_Parcel.get(navigatorIsEnabledMessage);
                if (obj == null) {
                    StringBuilder sb = new StringBuilder("NavigatorBackStack for ");
                    sb.append(p0.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0());
                    sb.append(" should already be created");
                    throw new IllegalStateException(sb.toString().toString());
                }
                navControllerNavigatorState = (NavControllerNavigatorState) obj;
            }
        }

        public final void IsEnabledMessageCompanion(NavBackStackEntry p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.IsEnabledMessage(p0);
        }

        @Override // androidx.view.NavigatorState
        public final NavBackStackEntry IsEnabledMessage(NavDestination p0, Bundle p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            NavBackStackEntry.Companion companion = NavBackStackEntry.INSTANCE;
            Context wakelockPlusApiCompanion = this.ColorUtils.getWakelockPlusApiCompanion();
            NavController navController = this.ColorUtils;
            return NavBackStackEntry.Companion.ColorUtils(wakelockPlusApiCompanion, p0, p1, navController.Messages_gKt == null ? Lifecycle.State.CREATED : navController.WakelockPlusApi, this.ColorUtils.IEngagementSignalsCallbackStubProxy);
        }

        @Override // androidx.view.NavigatorState
        public final void IsEnabledMessage(final NavBackStackEntry p0, final boolean p1) {
            final NavControllerNavigatorState navControllerNavigatorState = this;
            while (true) {
                Intrinsics.checkNotNullParameter(p0, "");
                Navigator navigatorIsEnabledMessage = navControllerNavigatorState.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessage(p0.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0());
                if (Intrinsics.areEqual(navigatorIsEnabledMessage, navControllerNavigatorState.FlutterError)) {
                    break;
                }
                Object obj = navControllerNavigatorState.ColorUtils.ICustomTabsService_Parcel.get(navigatorIsEnabledMessage);
                Intrinsics.checkNotNull(obj);
                navControllerNavigatorState = (NavControllerNavigatorState) obj;
            }
            Function1 function1 = navControllerNavigatorState.ColorUtils.IEngagementSignalsCallback_Parcel;
            if (function1 != null) {
                function1.invoke(p0);
                super.IsEnabledMessage(p0, p1);
                return;
            }
            NavController navController = navControllerNavigatorState.ColorUtils;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.navigation.NavController$NavControllerNavigatorState$pop$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage() {
                    super/*androidx.navigation.NavigatorState*/.IsEnabledMessage(p0, p1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(function0, "");
            int iIndexOf = navController.IsEnabledMessage().indexOf(p0);
            if (iIndexOf >= 0) {
                int i = iIndexOf + 1;
                if (i != navController.IsEnabledMessage().size()) {
                    navController.FlutterError(navController.IsEnabledMessage().get(i).ColorUtilsCompanion.Messages_gKt, true, false);
                }
                NavController.ColorUtilsCompanion(navController, p0);
                function0.invoke();
                navController.WakelockPlusApiCompanioncodec2.setEnabled(navController.ToggleMessage && navController.ColorUtilsCompanion() > 1);
                navController.ColorUtils();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:88:0x009b  */
        @Override // androidx.view.NavigatorState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ColorUtils(androidx.view.NavBackStackEntry r6) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.NavControllerNavigatorState.ColorUtils(androidx.navigation.NavBackStackEntry):void");
        }
    }

    public final void ColorUtilsCompanion(OnDestinationChangedListener onDestinationChangedListener) {
        Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
        this.ArtificialStackFrames.add(onDestinationChangedListener);
        if (!IsEnabledMessage().isEmpty()) {
            NavBackStackEntry navBackStackEntryLast = IsEnabledMessage().last();
            onDestinationChangedListener.IsEnabledMessage(this, navBackStackEntryLast.ColorUtilsCompanion, navBackStackEntryLast.getColorUtils());
        }
    }

    public final boolean Messages_gKt() {
        if (IsEnabledMessage().isEmpty()) {
            return false;
        }
        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
        NavDestination navDestination = navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null;
        Intrinsics.checkNotNull(navDestination);
        return FlutterError(navDestination.Messages_gKt, true, false) && ColorUtils();
    }

    final boolean FlutterError(int i, boolean z, final boolean z2) {
        NavDestination navDestination;
        if (IsEnabledMessage().isEmpty()) {
            return false;
        }
        ArrayList<Navigator> arrayList = new ArrayList();
        Iterator it = CollectionsKt.reversed(IsEnabledMessage()).iterator();
        while (true) {
            if (!it.hasNext()) {
                navDestination = null;
                break;
            }
            NavDestination navDestination2 = ((NavBackStackEntry) it.next()).ColorUtilsCompanion;
            Navigator navigatorIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(navDestination2.getWakelockPlusApiCompanionExternalSyntheticLambda0());
            if (z || navDestination2.Messages_gKt != i) {
                arrayList.add(navigatorIsEnabledMessage);
            }
            if (navDestination2.Messages_gKt == i) {
                navDestination = navDestination2;
                break;
            }
        }
        if (navDestination == null) {
            NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
            NavDestination.Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, i);
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayDeque<NavBackStackEntryState> arrayDeque = new ArrayDeque<>();
        for (Navigator navigator : arrayList) {
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            NavBackStackEntry navBackStackEntryLast = IsEnabledMessage().last();
            this.IEngagementSignalsCallback_Parcel = new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$popBackStackInternal$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(NavBackStackEntry navBackStackEntry) {
                    ColorUtilsCompanion(navBackStackEntry);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(NavBackStackEntry navBackStackEntry) {
                    Intrinsics.checkNotNullParameter(navBackStackEntry, "");
                    booleanRef2.element = true;
                    booleanRef.element = true;
                    this.ColorUtilsCompanion(navBackStackEntry, z2, arrayDeque);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            navigator.ColorUtilsCompanion(navBackStackEntryLast, z2);
            this.IEngagementSignalsCallback_Parcel = null;
            if (!booleanRef2.element) {
                break;
            }
        }
        if (z2) {
            if (!z) {
                for (NavDestination navDestination3 : SequencesKt.takeWhile(SequencesKt.generateSequence(navDestination, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$popBackStackInternal$3
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                    public final NavDestination invoke(NavDestination navDestination4) {
                        Intrinsics.checkNotNullParameter(navDestination4, "");
                        NavGraph navGraph = navDestination4.WakelockPlusApi;
                        if (navGraph == null || navGraph.ColorUtils != navDestination4.Messages_gKt) {
                            return null;
                        }
                        return navDestination4.WakelockPlusApi;
                    }
                }), new Function1<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$popBackStackInternal$4
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(NavDestination navDestination4) {
                        Intrinsics.checkNotNullParameter(navDestination4, "");
                        return Boolean.valueOf(!this.IsEnabledMessageCompanion.ColorUtilsCompanion.containsKey(Integer.valueOf(navDestination4.Messages_gKt)));
                    }

                    {
                        super(1);
                    }
                })) {
                    Map<Integer, String> map = this.ColorUtilsCompanion;
                    int i2 = navDestination3.Messages_gKt;
                    NavBackStackEntryState navBackStackEntryStateFirstOrNull = arrayDeque.firstOrNull();
                    map.put(Integer.valueOf(i2), navBackStackEntryStateFirstOrNull != null ? navBackStackEntryStateFirstOrNull.getId() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                NavBackStackEntryState navBackStackEntryStateFirst = arrayDeque.first();
                Iterator it2 = SequencesKt.takeWhile(SequencesKt.generateSequence(ColorUtils(navBackStackEntryStateFirst.getDestinationId()), new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$popBackStackInternal$6
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                    public final NavDestination invoke(NavDestination navDestination4) {
                        Intrinsics.checkNotNullParameter(navDestination4, "");
                        NavGraph navGraph = navDestination4.WakelockPlusApi;
                        if (navGraph == null || navGraph.ColorUtils != navDestination4.Messages_gKt) {
                            return null;
                        }
                        return navDestination4.WakelockPlusApi;
                    }
                }), new Function1<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$popBackStackInternal$7
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(NavDestination navDestination4) {
                        Intrinsics.checkNotNullParameter(navDestination4, "");
                        return Boolean.valueOf(!this.FlutterError.ColorUtilsCompanion.containsKey(Integer.valueOf(navDestination4.Messages_gKt)));
                    }

                    {
                        super(1);
                    }
                }).iterator();
                while (it2.hasNext()) {
                    this.ColorUtilsCompanion.put(Integer.valueOf(((NavDestination) it2.next()).Messages_gKt), navBackStackEntryStateFirst.getId());
                }
                this.ColorUtils.put(navBackStackEntryStateFirst.getId(), arrayDeque);
            }
        }
        this.WakelockPlusApiCompanioncodec2.setEnabled(this.ToggleMessage && ColorUtilsCompanion() > 1);
        return booleanRef.element;
    }

    static /* synthetic */ void ColorUtilsCompanion(NavController navController, NavBackStackEntry navBackStackEntry) {
        navController.ColorUtilsCompanion(navBackStackEntry, false, new ArrayDeque<>());
    }

    public final void ColorUtilsCompanion(NavBackStackEntry navBackStackEntry, boolean z, ArrayDeque<NavBackStackEntryState> arrayDeque) {
        NavControllerViewModel navControllerViewModel;
        StateFlow<Set<NavBackStackEntry>> stateFlowIsEnabledMessage;
        Set<NavBackStackEntry> setColorUtilsCompanion;
        NavBackStackEntry navBackStackEntryLast = IsEnabledMessage().last();
        if (!Intrinsics.areEqual(navBackStackEntryLast, navBackStackEntry)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(navBackStackEntry.ColorUtilsCompanion);
            sb.append(", which is not the top of the back stack (");
            sb.append(navBackStackEntryLast.ColorUtilsCompanion);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        IsEnabledMessage().removeLast();
        NavControllerNavigatorState navControllerNavigatorState = this.ICustomTabsService_Parcel.get(this.IsEnabledMessageCompanion.IsEnabledMessage(navBackStackEntryLast.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0()));
        boolean z2 = true;
        if ((navControllerNavigatorState == null || (stateFlowIsEnabledMessage = navControllerNavigatorState.IsEnabledMessage()) == null || (setColorUtilsCompanion = stateFlowIsEnabledMessage.ColorUtilsCompanion()) == null || !setColorUtilsCompanion.contains(navBackStackEntryLast)) && !this.IPostMessageService.containsKey(navBackStackEntryLast)) {
            z2 = false;
        }
        if (navBackStackEntryLast.getLifecycle().getState().isAtLeast(Lifecycle.State.CREATED)) {
            if (z) {
                Lifecycle.State state = Lifecycle.State.CREATED;
                Intrinsics.checkNotNullParameter(state, "");
                navBackStackEntryLast.ToggleMessageCompanion = state;
                navBackStackEntryLast.FlutterError();
                arrayDeque.addFirst(new NavBackStackEntryState(navBackStackEntryLast));
            }
            if (!z2) {
                Lifecycle.State state2 = Lifecycle.State.DESTROYED;
                Intrinsics.checkNotNullParameter(state2, "");
                navBackStackEntryLast.ToggleMessageCompanion = state2;
                navBackStackEntryLast.FlutterError();
                IsEnabledMessage(navBackStackEntryLast);
            } else {
                Lifecycle.State state3 = Lifecycle.State.CREATED;
                Intrinsics.checkNotNullParameter(state3, "");
                navBackStackEntryLast.ToggleMessageCompanion = state3;
                navBackStackEntryLast.FlutterError();
            }
        }
        if (z || z2 || (navControllerViewModel = this.IEngagementSignalsCallbackStubProxy) == null) {
            return;
        }
        String wakelockPlusApiCompanion = navBackStackEntryLast.getWakelockPlusApiCompanion();
        Intrinsics.checkNotNullParameter(wakelockPlusApiCompanion, "");
        ViewModelStore viewModelStoreRemove = navControllerViewModel.ColorUtilsCompanion.remove(wakelockPlusApiCompanion);
        if (viewModelStoreRemove != null) {
            viewModelStoreRemove.clear();
        }
    }

    public final boolean WakelockPlusApi() {
        Intent intent;
        if (ColorUtilsCompanion() == 1) {
            Activity activity = this._BOUNDARY;
            Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
            int i = 0;
            if ((extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null) {
                if (this.ToggleMessageCompanion) {
                    Activity activity2 = this._BOUNDARY;
                    Intrinsics.checkNotNull(activity2);
                    Intent intent2 = activity2.getIntent();
                    Bundle extras2 = intent2.getExtras();
                    Intrinsics.checkNotNull(extras2);
                    int[] intArray = extras2.getIntArray("android-support-nav:controller:deepLinkIds");
                    Intrinsics.checkNotNull(intArray);
                    List<Integer> mutableList = ArraysKt.toMutableList(intArray);
                    ArrayList parcelableArrayList = extras2.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                    int iIntValue = ((Number) CollectionsKt.removeLast(mutableList)).intValue();
                    if (parcelableArrayList != null) {
                    }
                    if (!mutableList.isEmpty()) {
                        NavDestination navDestinationColorUtils = ColorUtils(ToggleMessage(), iIntValue);
                        if (navDestinationColorUtils instanceof NavGraph) {
                            NavGraph.Companion companion = NavGraph.INSTANCE;
                            iIntValue = NavGraph.Companion.ColorUtilsCompanion((NavGraph) navDestinationColorUtils).Messages_gKt;
                        }
                        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
                        NavDestination navDestination = navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null;
                        if (navDestination != null && iIntValue == navDestination.Messages_gKt) {
                            NavDeepLinkBuilder navDeepLinkBuilder = new NavDeepLinkBuilder(this);
                            Bundle bundleColorUtils = BundleKt.ColorUtils(TuplesKt.to("android-support-nav:controller:deepLinkIntent", intent2));
                            Bundle bundle = extras2.getBundle("android-support-nav:controller:deepLinkExtras");
                            if (bundle != null) {
                                bundleColorUtils.putAll(bundle);
                            }
                            navDeepLinkBuilder.ColorUtilsCompanion = bundleColorUtils;
                            navDeepLinkBuilder.FlutterError.putExtra("android-support-nav:controller:deepLinkExtras", bundleColorUtils);
                            for (Object obj : mutableList) {
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                navDeepLinkBuilder.IsEnabledMessageCompanion.add(new NavDeepLinkBuilder.DeepLinkDestination(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i) : null));
                                if (navDeepLinkBuilder.IsEnabledMessage != null) {
                                    navDeepLinkBuilder.IsEnabledMessageCompanion();
                                }
                                i++;
                            }
                            navDeepLinkBuilder.ColorUtilsCompanion().FlutterError();
                            Activity activity3 = this._BOUNDARY;
                            if (activity3 != null) {
                                activity3.finish();
                            }
                            return true;
                        }
                    }
                }
                return false;
            }
            NavBackStackEntry navBackStackEntryLastOrNull2 = IsEnabledMessage().lastOrNull();
            NavDestination navDestination2 = navBackStackEntryLastOrNull2 != null ? navBackStackEntryLastOrNull2.ColorUtilsCompanion : null;
            Intrinsics.checkNotNull(navDestination2);
            int i2 = navDestination2.Messages_gKt;
            for (NavGraph navGraph = navDestination2.WakelockPlusApi; navGraph != null; navGraph = navGraph.WakelockPlusApi) {
                if (navGraph.ColorUtils == i2) {
                    i2 = navGraph.Messages_gKt;
                } else {
                    Bundle bundle2 = new Bundle();
                    Activity activity4 = this._BOUNDARY;
                    if (activity4 != null) {
                        Intrinsics.checkNotNull(activity4);
                        if (activity4.getIntent() != null) {
                            Activity activity5 = this._BOUNDARY;
                            Intrinsics.checkNotNull(activity5);
                            if (activity5.getIntent().getData() != null) {
                                Activity activity6 = this._BOUNDARY;
                                Intrinsics.checkNotNull(activity6);
                                bundle2.putParcelable("android-support-nav:controller:deepLinkIntent", activity6.getIntent());
                                NavGraph navGraph2 = this._CREATION;
                                Intrinsics.checkNotNull(navGraph2);
                                Activity activity7 = this._BOUNDARY;
                                Intrinsics.checkNotNull(activity7);
                                Intent intent3 = activity7.getIntent();
                                Intrinsics.checkNotNullExpressionValue(intent3, "");
                                NavDestination.DeepLinkMatch deepLinkMatchFlutterError = navGraph2.FlutterError(new NavDeepLinkRequest(intent3));
                                if (deepLinkMatchFlutterError != null) {
                                    bundle2.putAll(deepLinkMatchFlutterError.getFlutterError().FlutterError(deepLinkMatchFlutterError.getColorUtilsCompanion()));
                                }
                            }
                        }
                    }
                    NavDeepLinkBuilder navDeepLinkBuilderFlutterError = NavDeepLinkBuilder.FlutterError(new NavDeepLinkBuilder(this), navGraph.Messages_gKt);
                    navDeepLinkBuilderFlutterError.ColorUtilsCompanion = bundle2;
                    navDeepLinkBuilderFlutterError.FlutterError.putExtra("android-support-nav:controller:deepLinkExtras", bundle2);
                    navDeepLinkBuilderFlutterError.ColorUtilsCompanion().FlutterError();
                    Activity activity8 = this._BOUNDARY;
                    if (activity8 != null) {
                        activity8.finish();
                    }
                    return true;
                }
            }
            return false;
        }
        return Messages_gKt();
    }

    final int ColorUtilsCompanion() {
        ArrayDeque<NavBackStackEntry> arrayDequeIsEnabledMessage = IsEnabledMessage();
        int i = 0;
        if (!(arrayDequeIsEnabledMessage instanceof Collection) || !arrayDequeIsEnabledMessage.isEmpty()) {
            Iterator<NavBackStackEntry> it = arrayDequeIsEnabledMessage.iterator();
            while (it.hasNext()) {
                if ((!(it.next().ColorUtilsCompanion instanceof NavGraph)) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    final boolean ColorUtils() {
        while (!IsEnabledMessage().isEmpty() && (IsEnabledMessage().last().ColorUtilsCompanion instanceof NavGraph)) {
            ColorUtilsCompanion(IsEnabledMessage().last(), false, new ArrayDeque<>());
        }
        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
        if (navBackStackEntryLastOrNull != null) {
            this.ICustomTabsCallbackStubProxy.add(navBackStackEntryLastOrNull);
        }
        this.ICustomTabsService++;
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i = this.ICustomTabsService - 1;
        this.ICustomTabsService = i;
        if (i == 0) {
            List<NavBackStackEntry> mutableList = CollectionsKt.toMutableList((Collection) this.ICustomTabsCallbackStubProxy);
            this.ICustomTabsCallbackStubProxy.clear();
            for (NavBackStackEntry navBackStackEntry : mutableList) {
                Iterator<OnDestinationChangedListener> it = this.ArtificialStackFrames.iterator();
                while (it.hasNext()) {
                    it.next().IsEnabledMessage(this, navBackStackEntry.ColorUtilsCompanion, navBackStackEntry.getColorUtils());
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(navBackStackEntry);
            }
            this.ICustomTabsCallback.FlutterError(ToggleMessageCompanion());
        }
        return navBackStackEntryLastOrNull != null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        NavGraph navGraph;
        AtomicInteger atomicInteger;
        StateFlow<Set<NavBackStackEntry>> stateFlowIsEnabledMessage;
        Set<NavBackStackEntry> setColorUtilsCompanion;
        List<NavBackStackEntry> mutableList = CollectionsKt.toMutableList((Collection) IsEnabledMessage());
        if (mutableList.isEmpty()) {
            return;
        }
        NavGraph navGraph2 = ((NavBackStackEntry) CollectionsKt.last(mutableList)).ColorUtilsCompanion;
        if (navGraph2 instanceof FloatingWindow) {
            Iterator it = CollectionsKt.reversed(mutableList).iterator();
            while (it.hasNext()) {
                navGraph = ((NavBackStackEntry) it.next()).ColorUtilsCompanion;
                if (!(navGraph instanceof NavGraph) && !(navGraph instanceof FloatingWindow)) {
                    break;
                }
            }
            navGraph = null;
        } else {
            navGraph = null;
        }
        HashMap map = new HashMap();
        for (NavBackStackEntry navBackStackEntry : CollectionsKt.reversed(mutableList)) {
            Lifecycle.State state = navBackStackEntry.ToggleMessageCompanion;
            NavDestination navDestination = navBackStackEntry.ColorUtilsCompanion;
            if (navGraph2 != null && navDestination.Messages_gKt == navGraph2.Messages_gKt) {
                if (state != Lifecycle.State.RESUMED) {
                    NavControllerNavigatorState navControllerNavigatorState = this.ICustomTabsService_Parcel.get(this.IsEnabledMessageCompanion.IsEnabledMessage(navBackStackEntry.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0()));
                    if (!Intrinsics.areEqual((navControllerNavigatorState == null || (stateFlowIsEnabledMessage = navControllerNavigatorState.IsEnabledMessage()) == null || (setColorUtilsCompanion = stateFlowIsEnabledMessage.ColorUtilsCompanion()) == null) ? null : Boolean.valueOf(setColorUtilsCompanion.contains(navBackStackEntry)), Boolean.TRUE) && ((atomicInteger = this.IPostMessageService.get(navBackStackEntry)) == null || atomicInteger.get() != 0)) {
                        map.put(navBackStackEntry, Lifecycle.State.RESUMED);
                    } else {
                        map.put(navBackStackEntry, Lifecycle.State.STARTED);
                    }
                }
                navGraph2 = navGraph2.WakelockPlusApi;
            } else if (navGraph != null && navDestination.Messages_gKt == navGraph.Messages_gKt) {
                if (state == Lifecycle.State.RESUMED) {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    Intrinsics.checkNotNullParameter(state2, "");
                    navBackStackEntry.ToggleMessageCompanion = state2;
                    navBackStackEntry.FlutterError();
                } else if (state != Lifecycle.State.STARTED) {
                    map.put(navBackStackEntry, Lifecycle.State.STARTED);
                }
                navGraph = navGraph.WakelockPlusApi;
            } else {
                Lifecycle.State state3 = Lifecycle.State.CREATED;
                Intrinsics.checkNotNullParameter(state3, "");
                navBackStackEntry.ToggleMessageCompanion = state3;
                navBackStackEntry.FlutterError();
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : mutableList) {
            Lifecycle.State state4 = (Lifecycle.State) map.get(navBackStackEntry2);
            if (state4 != null) {
                Intrinsics.checkNotNullParameter(state4, "");
                navBackStackEntry2.ToggleMessageCompanion = state4;
                navBackStackEntry2.FlutterError();
            } else {
                navBackStackEntry2.FlutterError();
            }
        }
    }

    public final List<NavBackStackEntry> ToggleMessageCompanion() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.ICustomTabsService_Parcel.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = arrayList;
            Set<NavBackStackEntry> setColorUtilsCompanion = ((NavControllerNavigatorState) it.next()).IsEnabledMessage().ColorUtilsCompanion();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : setColorUtilsCompanion) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                if (!arrayList.contains(navBackStackEntry) && !navBackStackEntry.ToggleMessageCompanion.isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList3.add(obj);
                }
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        ArrayList arrayList4 = arrayList;
        ArrayDeque<NavBackStackEntry> arrayDequeIsEnabledMessage = IsEnabledMessage();
        ArrayList arrayList5 = new ArrayList();
        for (NavBackStackEntry navBackStackEntry2 : arrayDequeIsEnabledMessage) {
            NavBackStackEntry navBackStackEntry3 = navBackStackEntry2;
            if (!arrayList.contains(navBackStackEntry3) && navBackStackEntry3.ToggleMessageCompanion.isAtLeast(Lifecycle.State.STARTED)) {
                arrayList5.add(navBackStackEntry2);
            }
        }
        CollectionsKt.addAll(arrayList4, arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((NavBackStackEntry) obj2).ColorUtilsCompanion instanceof NavGraph)) {
                arrayList6.add(obj2);
            }
        }
        return arrayList6;
    }

    public NavInflater WakelockPlusApiCompanion() {
        return (NavInflater) this.ICustomTabsServiceStubProxy.getValue();
    }

    public final void IsEnabledMessage(NavGraph navGraph, Bundle bundle) {
        Activity activity;
        String strIsEnabledMessageCompanion;
        NavGraph navGraphIsEnabledMessage;
        NavGraph navGraph2;
        Bundle bundle2;
        NavGraph navGraphIsEnabledMessage2;
        NavGraph navGraph3;
        ArrayList<String> stringArrayList;
        Intrinsics.checkNotNullParameter(navGraph, "");
        int i = 0;
        if (!Intrinsics.areEqual(this._CREATION, navGraph)) {
            NavGraph navGraph4 = this._CREATION;
            if (navGraph4 != null) {
                for (Integer num : new ArrayList(this.ColorUtilsCompanion.keySet())) {
                    Intrinsics.checkNotNullExpressionValue(num, "");
                    int iIntValue = num.intValue();
                    Iterator<T> it = this.ICustomTabsService_Parcel.values().iterator();
                    while (it.hasNext()) {
                        ((NavControllerNavigatorState) it.next()).ColorUtilsCompanion = true;
                    }
                    boolean zFlutterError = FlutterError(iIntValue, (Bundle) null, (NavOptions) null, (Navigator.Extras) null);
                    Iterator<T> it2 = this.ICustomTabsService_Parcel.values().iterator();
                    while (it2.hasNext()) {
                        ((NavControllerNavigatorState) it2.next()).ColorUtilsCompanion = false;
                    }
                    if (zFlutterError) {
                        FlutterError(iIntValue, true, false);
                    }
                }
                FlutterError(navGraph4.Messages_gKt, true, false);
            }
            this._CREATION = navGraph;
            Bundle bundle3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (bundle3 != null && (stringArrayList = bundle3.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
                for (String str : stringArrayList) {
                    NavigatorProvider navigatorProvider = this.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullExpressionValue(str, "");
                    Navigator navigatorIsEnabledMessage = navigatorProvider.IsEnabledMessage(str);
                    Bundle bundle4 = bundle3.getBundle(str);
                    if (bundle4 != null) {
                        navigatorIsEnabledMessage.ColorUtilsCompanion(bundle4);
                    }
                }
            }
            Parcelable[] parcelableArr = this.IsEnabledMessage;
            if (parcelableArr != null) {
                for (Parcelable parcelable : parcelableArr) {
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelable;
                    NavDestination navDestinationColorUtils = ColorUtils(navBackStackEntryState.getDestinationId());
                    if (navDestinationColorUtils == null) {
                        NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
                        String strIsEnabledMessageCompanion2 = NavDestination.Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, navBackStackEntryState.getDestinationId());
                        StringBuilder sb = new StringBuilder("Restoring the Navigation back stack failed: destination ");
                        sb.append(strIsEnabledMessageCompanion2);
                        sb.append(" cannot be found from the current destination ");
                        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
                        sb.append(navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null);
                        throw new IllegalStateException(sb.toString());
                    }
                    NavBackStackEntry navBackStackEntryIsEnabledMessageCompanion = navBackStackEntryState.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, navDestinationColorUtils, this.Messages_gKt == null ? Lifecycle.State.CREATED : this.WakelockPlusApi, this.IEngagementSignalsCallbackStubProxy);
                    Navigator<? extends NavDestination> navigatorIsEnabledMessage2 = this.IsEnabledMessageCompanion.IsEnabledMessage(navDestinationColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda0());
                    Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> map = this.ICustomTabsService_Parcel;
                    NavControllerNavigatorState navControllerNavigatorState = map.get(navigatorIsEnabledMessage2);
                    if (navControllerNavigatorState == null) {
                        navControllerNavigatorState = new NavControllerNavigatorState(this, navigatorIsEnabledMessage2);
                        map.put(navigatorIsEnabledMessage2, navControllerNavigatorState);
                    }
                    IsEnabledMessage().add(navBackStackEntryIsEnabledMessageCompanion);
                    navControllerNavigatorState.IsEnabledMessageCompanion(navBackStackEntryIsEnabledMessageCompanion);
                    NavGraph navGraph5 = navBackStackEntryIsEnabledMessageCompanion.ColorUtilsCompanion.WakelockPlusApi;
                    if (navGraph5 != null) {
                        IsEnabledMessageCompanion(navBackStackEntryIsEnabledMessageCompanion, IsEnabledMessageCompanion(navGraph5.Messages_gKt));
                    }
                }
                this.WakelockPlusApiCompanioncodec2.setEnabled(this.ToggleMessage && ColorUtilsCompanion() > 1);
                this.IsEnabledMessage = null;
            }
            Collection collectionValues = MapsKt.toMap(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion).values();
            ArrayList<Navigator<? extends NavDestination>> arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (!((Navigator) obj).FlutterError) {
                    arrayList.add(obj);
                }
            }
            for (Navigator<? extends NavDestination> navigator : arrayList) {
                Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> map2 = this.ICustomTabsService_Parcel;
                NavControllerNavigatorState navControllerNavigatorState2 = map2.get(navigator);
                if (navControllerNavigatorState2 == null) {
                    navControllerNavigatorState2 = new NavControllerNavigatorState(this, navigator);
                    map2.put(navigator, navControllerNavigatorState2);
                }
                navigator.FlutterError(navControllerNavigatorState2);
            }
            if (this._CREATION != null && IsEnabledMessage().isEmpty()) {
                if (!this.ToggleMessageCompanion && (activity = this._BOUNDARY) != null) {
                    Intrinsics.checkNotNull(activity);
                    Intent intent = activity.getIntent();
                    if (intent != null) {
                        Bundle extras = intent.getExtras();
                        int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
                        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                        Bundle bundle5 = new Bundle();
                        Bundle bundle6 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                        if (bundle6 != null) {
                            bundle5.putAll(bundle6);
                        }
                        if (intArray == null || intArray.length == 0) {
                            NavGraph navGraph6 = this._CREATION;
                            Intrinsics.checkNotNull(navGraph6);
                            NavDestination.DeepLinkMatch deepLinkMatchFlutterError = navGraph6.FlutterError(new NavDeepLinkRequest(intent));
                            if (deepLinkMatchFlutterError != null) {
                                NavDestination flutterError = deepLinkMatchFlutterError.getFlutterError();
                                int[] iArrColorUtils = flutterError.ColorUtils(null);
                                Bundle bundleFlutterError = flutterError.FlutterError(deepLinkMatchFlutterError.getColorUtilsCompanion());
                                if (bundleFlutterError != null) {
                                    bundle5.putAll(bundleFlutterError);
                                }
                                intArray = iArrColorUtils;
                                parcelableArrayList = null;
                            }
                        }
                        if (intArray != null && intArray.length != 0) {
                            NavGraph navGraph7 = this._CREATION;
                            int length = intArray.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    strIsEnabledMessageCompanion = null;
                                    break;
                                }
                                int i3 = intArray[i2];
                                if (i2 == 0) {
                                    NavGraph navGraph8 = this._CREATION;
                                    Intrinsics.checkNotNull(navGraph8);
                                    navGraphIsEnabledMessage2 = navGraph8.Messages_gKt == i3 ? this._CREATION : null;
                                } else {
                                    Intrinsics.checkNotNull(navGraph7);
                                    navGraphIsEnabledMessage2 = navGraph7.IsEnabledMessage(i3, true);
                                }
                                if (navGraphIsEnabledMessage2 == null) {
                                    NavDestination.Companion companion2 = NavDestination.IsEnabledMessageCompanion;
                                    strIsEnabledMessageCompanion = NavDestination.Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, i3);
                                    break;
                                }
                                if (i2 != intArray.length - 1 && (navGraphIsEnabledMessage2 instanceof NavGraph)) {
                                    while (true) {
                                        navGraph3 = (NavGraph) navGraphIsEnabledMessage2;
                                        Intrinsics.checkNotNull(navGraph3);
                                        if (!(navGraph3.IsEnabledMessage(navGraph3.ColorUtils, true) instanceof NavGraph)) {
                                            break;
                                        } else {
                                            navGraphIsEnabledMessage2 = navGraph3.IsEnabledMessage(navGraph3.ColorUtils, true);
                                        }
                                    }
                                    navGraph7 = navGraph3;
                                }
                                i2++;
                            }
                            if (strIsEnabledMessageCompanion == null) {
                                bundle5.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                int length2 = intArray.length;
                                Bundle[] bundleArr = new Bundle[length2];
                                for (int i4 = 0; i4 < length2; i4++) {
                                    Bundle bundle7 = new Bundle();
                                    bundle7.putAll(bundle5);
                                    if (parcelableArrayList != null && (bundle2 = (Bundle) parcelableArrayList.get(i4)) != null) {
                                        bundle7.putAll(bundle2);
                                    }
                                    bundleArr[i4] = bundle7;
                                }
                                int flags = intent.getFlags();
                                int i5 = 268435456 & flags;
                                if (i5 != 0 && (flags & 32768) == 0) {
                                    intent.addFlags(32768);
                                    TaskStackBuilder taskStackBuilderColorUtils = TaskStackBuilder.ColorUtilsCompanion(this.WakelockPlusApiCompanion).ColorUtils(intent);
                                    Intrinsics.checkNotNullExpressionValue(taskStackBuilderColorUtils, "");
                                    taskStackBuilderColorUtils.FlutterError();
                                    Activity activity2 = this._BOUNDARY;
                                    if (activity2 != null) {
                                        activity2.finish();
                                        activity2.overridePendingTransition(0, 0);
                                        return;
                                    }
                                    return;
                                }
                                if (i5 != 0) {
                                    if (!IsEnabledMessage().isEmpty()) {
                                        NavGraph navGraph9 = this._CREATION;
                                        Intrinsics.checkNotNull(navGraph9);
                                        FlutterError(navGraph9.Messages_gKt, true, false);
                                    }
                                    while (i < intArray.length) {
                                        int i6 = intArray[i];
                                        Bundle bundle8 = bundleArr[i];
                                        final NavDestination navDestinationColorUtils2 = ColorUtils(i6);
                                        if (navDestinationColorUtils2 == null) {
                                            NavDestination.Companion companion3 = NavDestination.IsEnabledMessageCompanion;
                                            String strIsEnabledMessageCompanion3 = NavDestination.Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, i6);
                                            StringBuilder sb2 = new StringBuilder("Deep Linking failed: destination ");
                                            sb2.append(strIsEnabledMessageCompanion3);
                                            sb2.append(" cannot be found from the current destination ");
                                            NavBackStackEntry navBackStackEntryLastOrNull2 = IsEnabledMessage().lastOrNull();
                                            sb2.append(navBackStackEntryLastOrNull2 != null ? navBackStackEntryLastOrNull2.ColorUtilsCompanion : null);
                                            throw new IllegalStateException(sb2.toString());
                                        }
                                        ColorUtilsCompanion(navDestinationColorUtils2, bundle8, NavOptionsBuilderKt.ColorUtilsCompanion(new Function1<NavOptionsBuilder, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final /* synthetic */ Unit invoke(NavOptionsBuilder navOptionsBuilder) {
                                                FlutterError(navOptionsBuilder);
                                                return Unit.INSTANCE;
                                            }

                                            public final void FlutterError(NavOptionsBuilder navOptionsBuilder) {
                                                Intrinsics.checkNotNullParameter(navOptionsBuilder, "");
                                                AnonymousClass1 anonymousClass1 = new Function1<AnimBuilder, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2.1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final /* synthetic */ Unit invoke(AnimBuilder animBuilder) {
                                                        FlutterError(animBuilder);
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void FlutterError(AnimBuilder animBuilder) {
                                                        Intrinsics.checkNotNullParameter(animBuilder, "");
                                                        animBuilder.ColorUtils = 0;
                                                        animBuilder.IsEnabledMessageCompanion = 0;
                                                    }
                                                };
                                                Intrinsics.checkNotNullParameter(anonymousClass1, "");
                                                AnimBuilder animBuilder = new AnimBuilder();
                                                anonymousClass1.invoke(animBuilder);
                                                NavOptions.Builder builder = navOptionsBuilder.FlutterError;
                                                builder.ColorUtils = animBuilder.ColorUtils;
                                                builder.IsEnabledMessage = animBuilder.IsEnabledMessageCompanion;
                                                builder.FlutterError = animBuilder.ColorUtilsCompanion;
                                                builder.IsEnabledMessageCompanion = animBuilder.FlutterError;
                                                if (navDestinationColorUtils2 instanceof NavGraph) {
                                                    NavDestination.Companion companion4 = NavDestination.IsEnabledMessageCompanion;
                                                    Sequence<NavDestination> sequenceIsEnabledMessageCompanion = NavDestination.Companion.IsEnabledMessageCompanion(navDestinationColorUtils2);
                                                    NavController navController = this;
                                                    for (NavDestination navDestination : sequenceIsEnabledMessageCompanion) {
                                                        NavBackStackEntry navBackStackEntryLastOrNull3 = navController.IsEnabledMessage().lastOrNull();
                                                        NavDestination navDestination2 = navBackStackEntryLastOrNull3 != null ? navBackStackEntryLastOrNull3.ColorUtilsCompanion : null;
                                                        if (Intrinsics.areEqual(navDestination, navDestination2 != null ? navDestination2.WakelockPlusApi : null)) {
                                                            return;
                                                        }
                                                    }
                                                    if (NavController.WakelockPlusApiCodec) {
                                                        NavGraph.Companion companion5 = NavGraph.INSTANCE;
                                                        int i7 = NavGraph.Companion.ColorUtilsCompanion(this.ToggleMessage()).Messages_gKt;
                                                        AnonymousClass2 anonymousClass2 = new Function1<PopUpToBuilder, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2.2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final /* synthetic */ Unit invoke(PopUpToBuilder popUpToBuilder) {
                                                                FlutterError(popUpToBuilder);
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void FlutterError(PopUpToBuilder popUpToBuilder) {
                                                                Intrinsics.checkNotNullParameter(popUpToBuilder, "");
                                                                popUpToBuilder.ColorUtils = true;
                                                            }
                                                        };
                                                        Intrinsics.checkNotNullParameter(anonymousClass2, "");
                                                        navOptionsBuilder.ColorUtils = i7;
                                                        navOptionsBuilder.IsEnabledMessage = false;
                                                        PopUpToBuilder popUpToBuilder = new PopUpToBuilder();
                                                        anonymousClass2.invoke(popUpToBuilder);
                                                        navOptionsBuilder.IsEnabledMessage = popUpToBuilder.FlutterError;
                                                        navOptionsBuilder.Messages_gKt = popUpToBuilder.ColorUtils;
                                                    }
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }
                                        }), null);
                                        i++;
                                    }
                                    return;
                                }
                                NavGraph navGraph10 = this._CREATION;
                                int length3 = intArray.length;
                                for (int i7 = 0; i7 < length3; i7++) {
                                    int i8 = intArray[i7];
                                    Bundle bundle9 = bundleArr[i7];
                                    if (i7 != 0) {
                                        Intrinsics.checkNotNull(navGraph10);
                                        navGraphIsEnabledMessage = navGraph10.IsEnabledMessage(i8, true);
                                    } else {
                                        navGraphIsEnabledMessage = this._CREATION;
                                    }
                                    if (navGraphIsEnabledMessage == null) {
                                        NavDestination.Companion companion4 = NavDestination.IsEnabledMessageCompanion;
                                        String strIsEnabledMessageCompanion4 = NavDestination.Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, i8);
                                        StringBuilder sb3 = new StringBuilder("Deep Linking failed: destination ");
                                        sb3.append(strIsEnabledMessageCompanion4);
                                        sb3.append(" cannot be found in graph ");
                                        sb3.append(navGraph10);
                                        throw new IllegalStateException(sb3.toString());
                                    }
                                    if (i7 != intArray.length - 1) {
                                        if (navGraphIsEnabledMessage instanceof NavGraph) {
                                            while (true) {
                                                navGraph2 = (NavGraph) navGraphIsEnabledMessage;
                                                Intrinsics.checkNotNull(navGraph2);
                                                if (!(navGraph2.IsEnabledMessage(navGraph2.ColorUtils, true) instanceof NavGraph)) {
                                                    break;
                                                } else {
                                                    navGraphIsEnabledMessage = navGraph2.IsEnabledMessage(navGraph2.ColorUtils, true);
                                                }
                                            }
                                            navGraph10 = navGraph2;
                                        }
                                    } else {
                                        NavOptions.Builder builder = new NavOptions.Builder();
                                        NavGraph navGraph11 = this._CREATION;
                                        Intrinsics.checkNotNull(navGraph11);
                                        NavOptions.Builder builderColorUtils = NavOptions.Builder.ColorUtils(builder, navGraph11.Messages_gKt, true);
                                        builderColorUtils.ColorUtils = 0;
                                        builderColorUtils.IsEnabledMessage = 0;
                                        ColorUtilsCompanion(navGraphIsEnabledMessage, bundle9, builderColorUtils.FlutterError(), null);
                                    }
                                }
                                this.ToggleMessageCompanion = true;
                                return;
                            }
                        }
                    }
                }
                NavGraph navGraph12 = this._CREATION;
                Intrinsics.checkNotNull(navGraph12);
                ColorUtilsCompanion(navGraph12, bundle, null, null);
                return;
            }
            ColorUtils();
            return;
        }
        int iIsEnabledMessage = navGraph.FlutterError().IsEnabledMessage();
        while (i < iIsEnabledMessage) {
            NavDestination navDestinationWakelockPlusApiCompanion = navGraph.FlutterError().WakelockPlusApiCompanion(i);
            NavGraph navGraph13 = this._CREATION;
            Intrinsics.checkNotNull(navGraph13);
            navGraph13.FlutterError().FlutterError(i, navDestinationWakelockPlusApiCompanion);
            ArrayDeque<NavBackStackEntry> arrayDequeIsEnabledMessage = IsEnabledMessage();
            ArrayList<NavBackStackEntry> arrayList2 = new ArrayList();
            for (NavBackStackEntry navBackStackEntry : arrayDequeIsEnabledMessage) {
                NavBackStackEntry navBackStackEntry2 = navBackStackEntry;
                if (navDestinationWakelockPlusApiCompanion != null && navBackStackEntry2.ColorUtilsCompanion.Messages_gKt == navDestinationWakelockPlusApiCompanion.Messages_gKt) {
                    arrayList2.add(navBackStackEntry);
                }
            }
            for (NavBackStackEntry navBackStackEntry3 : arrayList2) {
                Intrinsics.checkNotNullExpressionValue(navDestinationWakelockPlusApiCompanion, "");
                Intrinsics.checkNotNullParameter(navDestinationWakelockPlusApiCompanion, "");
                navBackStackEntry3.ColorUtilsCompanion = navDestinationWakelockPlusApiCompanion;
            }
            i++;
        }
    }

    private NavDestination ColorUtils(int i) {
        NavGraph navGraph;
        NavGraph navGraph2 = this._CREATION;
        if (navGraph2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(navGraph2);
        if (navGraph2.Messages_gKt == i) {
            return this._CREATION;
        }
        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
        if (navBackStackEntryLastOrNull == null || (navGraph = navBackStackEntryLastOrNull.ColorUtilsCompanion) == null) {
            NavGraph navGraph3 = this._CREATION;
            Intrinsics.checkNotNull(navGraph3);
            navGraph = navGraph3;
        }
        return ColorUtils(navGraph, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(int r7, android.os.Bundle r8, androidx.view.NavOptions r9) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.NavController.IsEnabledMessageCompanion(int, android.os.Bundle, androidx.navigation.NavOptions):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0144 A[LOOP:1: B:185:0x013e->B:187:0x0144, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(final androidx.view.NavDestination r9, android.os.Bundle r10, androidx.view.NavOptions r11, androidx.navigation.Navigator.Extras r12) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.NavController.ColorUtilsCompanion(androidx.navigation.NavDestination, android.os.Bundle, androidx.navigation.NavOptions, androidx.navigation.Navigator$Extras):void");
    }

    private final boolean FlutterError(int i, final Bundle bundle, NavOptions navOptions, Navigator.Extras extras) {
        NavBackStackEntry navBackStackEntry;
        NavDestination navDestination;
        if (!this.ColorUtilsCompanion.containsKey(Integer.valueOf(i))) {
            return false;
        }
        final String str = this.ColorUtilsCompanion.get(Integer.valueOf(i));
        CollectionsKt.removeAll(this.ColorUtilsCompanion.values(), new Function1<String, Boolean>() { // from class: androidx.navigation.NavController$restoreStateInternal$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String str2) {
                return Boolean.valueOf(Intrinsics.areEqual(str2, str));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        final List<NavBackStackEntry> listIsEnabledMessageCompanion = IsEnabledMessageCompanion((ArrayDeque<NavBackStackEntryState>) TypeIntrinsics.asMutableMap(this.ColorUtils).remove(str));
        ArrayList<List<NavBackStackEntry>> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listIsEnabledMessageCompanion) {
            if (!(((NavBackStackEntry) obj).ColorUtilsCompanion instanceof NavGraph)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            String wakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            if (!it.hasNext()) {
                break;
            }
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) it.next();
            List list = (List) CollectionsKt.lastOrNull((List) arrayList);
            if (list != null && (navBackStackEntry = (NavBackStackEntry) CollectionsKt.last(list)) != null && (navDestination = navBackStackEntry.ColorUtilsCompanion) != null) {
                wakelockPlusApiCompanionExternalSyntheticLambda0 = navDestination.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            }
            if (Intrinsics.areEqual(wakelockPlusApiCompanionExternalSyntheticLambda0, navBackStackEntry2.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0())) {
                list.add(navBackStackEntry2);
            } else {
                arrayList.add(CollectionsKt.mutableListOf(navBackStackEntry2));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        for (List<NavBackStackEntry> list2 : arrayList) {
            Navigator navigatorIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(((NavBackStackEntry) CollectionsKt.first((List) list2)).ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0());
            final Ref.IntRef intRef = new Ref.IntRef();
            this.CoroutineDebuggingKt = new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$restoreStateInternal$4
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(NavBackStackEntry navBackStackEntry3) {
                    IsEnabledMessage(navBackStackEntry3);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(NavBackStackEntry navBackStackEntry3) {
                    List<NavBackStackEntry> listEmptyList;
                    Intrinsics.checkNotNullParameter(navBackStackEntry3, "");
                    booleanRef.element = true;
                    int iIndexOf = listIsEnabledMessageCompanion.indexOf(navBackStackEntry3);
                    if (iIndexOf != -1) {
                        int i2 = iIndexOf + 1;
                        listEmptyList = listIsEnabledMessageCompanion.subList(intRef.element, i2);
                        intRef.element = i2;
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    this.ColorUtils(navBackStackEntry3.ColorUtilsCompanion, bundle, navBackStackEntry3, listEmptyList);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            navigatorIsEnabledMessage.ColorUtils(list2, navOptions, extras);
            this.CoroutineDebuggingKt = null;
        }
        return booleanRef.element;
    }

    private final List<NavBackStackEntry> IsEnabledMessageCompanion(ArrayDeque<NavBackStackEntryState> arrayDeque) {
        NavGraph navGraphToggleMessage;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
        if (navBackStackEntryLastOrNull == null || (navGraphToggleMessage = navBackStackEntryLastOrNull.ColorUtilsCompanion) == null) {
            navGraphToggleMessage = ToggleMessage();
        }
        if (arrayDeque != null) {
            for (NavBackStackEntryState navBackStackEntryState : arrayDeque) {
                NavDestination navDestinationColorUtils = ColorUtils(navGraphToggleMessage, navBackStackEntryState.getDestinationId());
                if (navDestinationColorUtils == null) {
                    NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
                    String strIsEnabledMessageCompanion = NavDestination.Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, navBackStackEntryState.getDestinationId());
                    StringBuilder sb = new StringBuilder("Restore State failed: destination ");
                    sb.append(strIsEnabledMessageCompanion);
                    sb.append(" cannot be found from the current destination ");
                    sb.append(navGraphToggleMessage);
                    throw new IllegalStateException(sb.toString().toString());
                }
                arrayList.add(navBackStackEntryState.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, navDestinationColorUtils, this.Messages_gKt == null ? Lifecycle.State.CREATED : this.WakelockPlusApi, this.IEngagementSignalsCallbackStubProxy));
                navGraphToggleMessage = navDestinationColorUtils;
            }
        }
        return arrayList;
    }

    public void ColorUtilsCompanion(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        if (Intrinsics.areEqual(lifecycleOwner, this.Messages_gKt)) {
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.Messages_gKt;
        if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.removeObserver(this.IEngagementSignalsCallback);
        }
        this.Messages_gKt = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this.IEngagementSignalsCallback);
    }

    public void ColorUtils(OnBackPressedDispatcher onBackPressedDispatcher) {
        Intrinsics.checkNotNullParameter(onBackPressedDispatcher, "");
        if (Intrinsics.areEqual(onBackPressedDispatcher, this.IEngagementSignalsCallbackDefault)) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.Messages_gKt;
        if (lifecycleOwner == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()".toString());
        }
        this.WakelockPlusApiCompanioncodec2.remove();
        this.IEngagementSignalsCallbackDefault = onBackPressedDispatcher;
        onBackPressedDispatcher.IsEnabledMessageCompanion(lifecycleOwner, this.WakelockPlusApiCompanioncodec2);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        lifecycle.removeObserver(this.IEngagementSignalsCallback);
        lifecycle.addObserver(this.IEngagementSignalsCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtilsCompanion(boolean r3) {
        /*
            r2 = this;
            r2.ToggleMessage = r3
            androidx.activity.OnBackPressedCallback r0 = r2.WakelockPlusApiCompanioncodec2
            if (r3 == 0) goto Ld
            int r3 = r2.ColorUtilsCompanion()
            r1 = 1
            if (r3 > r1) goto Le
        Ld:
            r1 = 0
        Le:
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.NavController.ColorUtilsCompanion(boolean):void");
    }

    public void ColorUtilsCompanion(ViewModelStore viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "");
        NavControllerViewModel navControllerViewModel = this.IEngagementSignalsCallbackStubProxy;
        NavControllerViewModel.Companion companion = NavControllerViewModel.INSTANCE;
        if (Intrinsics.areEqual(navControllerViewModel, NavControllerViewModel.Companion.ColorUtilsCompanion(viewModelStore))) {
            return;
        }
        if (!IsEnabledMessage().isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
        }
        NavControllerViewModel.Companion companion2 = NavControllerViewModel.INSTANCE;
        this.IEngagementSignalsCallbackStubProxy = NavControllerViewModel.Companion.ColorUtilsCompanion(viewModelStore);
    }

    public final NavBackStackEntry IsEnabledMessageCompanion(int i) {
        NavBackStackEntry navBackStackEntryPrevious;
        ArrayDeque<NavBackStackEntry> arrayDequeIsEnabledMessage = IsEnabledMessage();
        ListIterator<NavBackStackEntry> listIterator = arrayDequeIsEnabledMessage.listIterator(arrayDequeIsEnabledMessage.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                navBackStackEntryPrevious = null;
                break;
            }
            navBackStackEntryPrevious = listIterator.previous();
            if (navBackStackEntryPrevious.ColorUtilsCompanion.Messages_gKt == i) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry = navBackStackEntryPrevious;
        if (navBackStackEntry != null) {
            return navBackStackEntry;
        }
        StringBuilder sb = new StringBuilder("No destination with ID ");
        sb.append(i);
        sb.append(" is on the NavController's back stack. The current destination is ");
        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
        sb.append(navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final NavBackStackEntry ColorUtils(String str) {
        NavBackStackEntry navBackStackEntryPrevious;
        Intrinsics.checkNotNullParameter(str, "");
        ArrayDeque<NavBackStackEntry> arrayDequeIsEnabledMessage = IsEnabledMessage();
        ListIterator<NavBackStackEntry> listIterator = arrayDequeIsEnabledMessage.listIterator(arrayDequeIsEnabledMessage.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                navBackStackEntryPrevious = null;
                break;
            }
            navBackStackEntryPrevious = listIterator.previous();
            if (Intrinsics.areEqual(navBackStackEntryPrevious.ColorUtilsCompanion.WakelockPlusApiCompanion, str)) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry = navBackStackEntryPrevious;
        if (navBackStackEntry != null) {
            return navBackStackEntry;
        }
        StringBuilder sb = new StringBuilder("No destination with route ");
        sb.append(str);
        sb.append(" is on the NavController's back stack. The current destination is ");
        NavBackStackEntry navBackStackEntryLastOrNull = IsEnabledMessage().lastOrNull();
        sb.append(navBackStackEntryLastOrNull != null ? navBackStackEntryLastOrNull.ColorUtilsCompanion : null);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/navigation/NavController$Companion;", "", "<init>", "()V", "", "WakelockPlusApiCodec", "Z", "ColorUtilsCompanion"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(NavController navController, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(event, "");
        Lifecycle.State targetState = event.getTargetState();
        Intrinsics.checkNotNullExpressionValue(targetState, "");
        navController.WakelockPlusApi = targetState;
        if (navController._CREATION != null) {
            for (NavBackStackEntry navBackStackEntry : navController.IsEnabledMessage()) {
                Intrinsics.checkNotNullParameter(event, "");
                Lifecycle.State targetState2 = event.getTargetState();
                Intrinsics.checkNotNullExpressionValue(targetState2, "");
                navBackStackEntry.FlutterError = targetState2;
                navBackStackEntry.FlutterError();
            }
        }
    }

    public final void ColorUtils(NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List<NavBackStackEntry> list) {
        NavBackStackEntry navBackStackEntryPrevious;
        NavBackStackEntry navBackStackEntryPrevious2;
        NavDestination navDestination2 = navBackStackEntry.ColorUtilsCompanion;
        if (!(navDestination2 instanceof FloatingWindow)) {
            while (!IsEnabledMessage().isEmpty() && (IsEnabledMessage().last().ColorUtilsCompanion instanceof FloatingWindow) && FlutterError(IsEnabledMessage().last().ColorUtilsCompanion.Messages_gKt, true, false)) {
            }
        }
        ArrayDeque<NavBackStackEntry> arrayDeque = new ArrayDeque();
        NavBackStackEntry navBackStackEntry2 = null;
        if (navDestination instanceof NavGraph) {
            NavGraph navGraph = navDestination2;
            do {
                Intrinsics.checkNotNull(navGraph);
                NavGraph navGraph2 = navGraph.WakelockPlusApi;
                if (navGraph2 != null) {
                    ListIterator<NavBackStackEntry> listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            navBackStackEntryPrevious2 = listIterator.previous();
                            if (Intrinsics.areEqual(navBackStackEntryPrevious2.ColorUtilsCompanion, navGraph2)) {
                                break;
                            }
                        } else {
                            navBackStackEntryPrevious2 = null;
                            break;
                        }
                    }
                    NavBackStackEntry navBackStackEntryColorUtils = navBackStackEntryPrevious2;
                    if (navBackStackEntryColorUtils == null) {
                        NavBackStackEntry.Companion companion = NavBackStackEntry.INSTANCE;
                        navBackStackEntryColorUtils = NavBackStackEntry.Companion.ColorUtils(this.WakelockPlusApiCompanion, navGraph2, bundle, this.Messages_gKt == null ? Lifecycle.State.CREATED : this.WakelockPlusApi, this.IEngagementSignalsCallbackStubProxy);
                    }
                    arrayDeque.addFirst(navBackStackEntryColorUtils);
                    if ((!IsEnabledMessage().isEmpty()) && IsEnabledMessage().last().ColorUtilsCompanion == navGraph2) {
                        ColorUtilsCompanion(IsEnabledMessage().last(), false, new ArrayDeque<>());
                    }
                }
                navGraph = navGraph2;
                if (navGraph == null) {
                    break;
                }
            } while (navGraph != navDestination);
        }
        NavGraph navGraph3 = arrayDeque.isEmpty() ? navDestination2 : ((NavBackStackEntry) arrayDeque.first()).ColorUtilsCompanion;
        while (navGraph3 != null && ColorUtils(navGraph3.Messages_gKt) == null) {
            NavGraph navGraph4 = navGraph3.WakelockPlusApi;
            if (navGraph4 != null) {
                ListIterator<NavBackStackEntry> listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        navBackStackEntryPrevious = listIterator2.previous();
                        if (Intrinsics.areEqual(navBackStackEntryPrevious.ColorUtilsCompanion, navGraph4)) {
                            break;
                        }
                    } else {
                        navBackStackEntryPrevious = null;
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntryColorUtils2 = navBackStackEntryPrevious;
                if (navBackStackEntryColorUtils2 == null) {
                    NavBackStackEntry.Companion companion2 = NavBackStackEntry.INSTANCE;
                    navBackStackEntryColorUtils2 = NavBackStackEntry.Companion.ColorUtils(this.WakelockPlusApiCompanion, navGraph4, navGraph4.FlutterError(bundle), this.Messages_gKt == null ? Lifecycle.State.CREATED : this.WakelockPlusApi, this.IEngagementSignalsCallbackStubProxy);
                }
                arrayDeque.addFirst(navBackStackEntryColorUtils2);
            }
            navGraph3 = navGraph4;
        }
        if (!arrayDeque.isEmpty()) {
            navDestination2 = ((NavBackStackEntry) arrayDeque.last()).ColorUtilsCompanion;
        }
        while (!IsEnabledMessage().isEmpty() && (IsEnabledMessage().last().ColorUtilsCompanion instanceof NavGraph) && ((NavGraph) IsEnabledMessage().last().ColorUtilsCompanion).IsEnabledMessage(navDestination2.Messages_gKt, false) == null) {
            ColorUtilsCompanion(IsEnabledMessage().last(), false, new ArrayDeque<>());
        }
        NavBackStackEntry navBackStackEntryFirstOrNull = IsEnabledMessage().firstOrNull();
        if (navBackStackEntryFirstOrNull == null) {
            navBackStackEntryFirstOrNull = (NavBackStackEntry) arrayDeque.firstOrNull();
        }
        if (!Intrinsics.areEqual(navBackStackEntryFirstOrNull != null ? navBackStackEntryFirstOrNull.ColorUtilsCompanion : null, this._CREATION)) {
            ListIterator<NavBackStackEntry> listIterator3 = list.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                NavBackStackEntry navBackStackEntryPrevious3 = listIterator3.previous();
                NavDestination navDestination3 = navBackStackEntryPrevious3.ColorUtilsCompanion;
                NavGraph navGraph5 = this._CREATION;
                Intrinsics.checkNotNull(navGraph5);
                if (Intrinsics.areEqual(navDestination3, navGraph5)) {
                    navBackStackEntry2 = navBackStackEntryPrevious3;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntryColorUtils3 = navBackStackEntry2;
            if (navBackStackEntryColorUtils3 == null) {
                NavBackStackEntry.Companion companion3 = NavBackStackEntry.INSTANCE;
                Context context = this.WakelockPlusApiCompanion;
                NavGraph navGraph6 = this._CREATION;
                Intrinsics.checkNotNull(navGraph6);
                NavGraph navGraph7 = navGraph6;
                NavGraph navGraph8 = this._CREATION;
                Intrinsics.checkNotNull(navGraph8);
                navBackStackEntryColorUtils3 = NavBackStackEntry.Companion.ColorUtils(context, navGraph7, navGraph8.FlutterError(bundle), this.Messages_gKt == null ? Lifecycle.State.CREATED : this.WakelockPlusApi, this.IEngagementSignalsCallbackStubProxy);
            }
            arrayDeque.addFirst(navBackStackEntryColorUtils3);
        }
        for (NavBackStackEntry navBackStackEntry3 : arrayDeque) {
            NavControllerNavigatorState navControllerNavigatorState = this.ICustomTabsService_Parcel.get(this.IsEnabledMessageCompanion.IsEnabledMessage(navBackStackEntry3.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda0()));
            if (navControllerNavigatorState == null) {
                StringBuilder sb = new StringBuilder("NavigatorBackStack for ");
                sb.append(navDestination.getWakelockPlusApiCompanionExternalSyntheticLambda0());
                sb.append(" should already be created");
                throw new IllegalStateException(sb.toString().toString());
            }
            navControllerNavigatorState.IsEnabledMessageCompanion(navBackStackEntry3);
        }
        ArrayDeque arrayDeque2 = arrayDeque;
        IsEnabledMessage().addAll(arrayDeque2);
        IsEnabledMessage().add(navBackStackEntry);
        for (NavBackStackEntry navBackStackEntry4 : CollectionsKt.plus((Collection<? extends NavBackStackEntry>) arrayDeque2, navBackStackEntry)) {
            NavGraph navGraph9 = navBackStackEntry4.ColorUtilsCompanion.WakelockPlusApi;
            if (navGraph9 != null) {
                IsEnabledMessageCompanion(navBackStackEntry4, IsEnabledMessageCompanion(navGraph9.Messages_gKt));
            }
        }
    }

    private static NavDestination ColorUtils(NavDestination navDestination, int i) {
        NavGraph navGraph;
        if (navDestination.Messages_gKt == i) {
            return navDestination;
        }
        if (navDestination instanceof NavGraph) {
            navGraph = (NavGraph) navDestination;
        } else {
            navGraph = navDestination.WakelockPlusApi;
            Intrinsics.checkNotNull(navGraph);
        }
        return navGraph.IsEnabledMessage(i, true);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Context getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    public ArrayDeque<NavBackStackEntry> IsEnabledMessage() {
        return this.ICustomTabsCallbackDefault;
    }
}
