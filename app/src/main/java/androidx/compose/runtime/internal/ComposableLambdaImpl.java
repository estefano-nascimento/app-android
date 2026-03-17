package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u0011JJ\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u0013JT\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\u0015J^\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jh\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u001aJr\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u001cJ|\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u008e\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\"J\u0098\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010$J¢\u0001\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b&\u0010'J¬\u0001\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b&\u0010)J¶\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010+JÀ\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010-JÊ\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010*\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001e\u0010/JÔ\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u00101JÞ\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010.\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u00103J\u0017\u0010&\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u00105R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u00106R\u0014\u0010\u001e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0018\u0010\u000e\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00109R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010:8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010<"}, d2 = {"Landroidx/compose/runtime/internal/ComposableLambdaImpl;", "Landroidx/compose/runtime/internal/ComposableLambda;", "", "p0", "", "p1", "", "p2", "<init>", "(IZLjava/lang/Object;)V", "Landroidx/compose/runtime/Composer;", "IsEnabledMessage", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p3", "FlutterError", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p4", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p5", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p6", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p7", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p8", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p9", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p10", "IsEnabledMessageCompanion", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "p11", "p12", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p13", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p14", "ColorUtilsCompanion", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p15", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p16", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p17", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p18", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p19", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "p20", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "", "(Landroidx/compose/runtime/Composer;)V", "Ljava/lang/Object;", "I", "Landroidx/compose/runtime/RecomposeScope;", "Landroidx/compose/runtime/RecomposeScope;", "", "Ljava/util/List;", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposableLambdaImpl implements ComposableLambda {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final boolean IsEnabledMessage;
    Object ColorUtilsCompanion;
    RecomposeScope FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    List<RecomposeScope> ColorUtils;
    private final int IsEnabledMessageCompanion;

    public ComposableLambdaImpl(int i, boolean z, Object obj) {
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = z;
        this.ColorUtilsCompanion = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Composer composer, Integer num) {
        int iIntValue = num.intValue();
        Composer composerFlutterError = composer.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(0) : ComposableLambdaKt.IsEnabledMessageCompanion(0);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 2)).invoke(composerFlutterError, Integer.valueOf(iIntValue | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            Intrinsics.checkNotNull(this, "");
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(this, 2));
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Composer composer, Integer num) {
        return IsEnabledMessage(obj, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Composer composer, Integer num) {
        return FlutterError(obj, obj2, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function5
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Composer composer, Integer num) {
        return FlutterError(obj, obj2, obj3, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function6
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, Integer num) {
        return FlutterError(obj, obj2, obj3, obj4, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function7
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Composer composer, Integer num) {
        return IsEnabledMessage(obj, obj2, obj3, obj4, obj5, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function8
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Composer composer, Integer num) {
        return ColorUtils(obj, obj2, obj3, obj4, obj5, obj6, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function9
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Composer composer, Integer num) {
        return ColorUtils(obj, obj2, obj3, obj4, obj5, obj6, obj7, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function10
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Composer composer, Integer num) {
        return ColorUtils(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function11
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Composer composer, Integer num) {
        return IsEnabledMessageCompanion(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, composer, num.intValue());
    }

    @Override // kotlin.jvm.functions.Function13
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Composer composer, Integer num, Integer num2) {
        return IsEnabledMessageCompanion(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function14
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Composer composer, Integer num, Integer num2) {
        return FlutterError(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function15
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Composer composer, Integer num, Integer num2) {
        return ColorUtilsCompanion(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function16
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Composer composer, Integer num, Integer num2) {
        return ColorUtilsCompanion(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function17
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Composer composer, Integer num, Integer num2) {
        return FlutterError(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function18
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Composer composer, Integer num, Integer num2) {
        return IsEnabledMessage(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function19
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Composer composer, Integer num, Integer num2) {
        return IsEnabledMessageCompanion(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function20
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Composer composer, Integer num, Integer num2) {
        return FlutterError(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, composer, num.intValue(), num2.intValue());
    }

    @Override // kotlin.jvm.functions.Function21
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Composer composer, Integer num, Integer num2) {
        return IsEnabledMessage(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, composer, num.intValue(), num2.intValue());
    }

    private final void ColorUtilsCompanion(Composer p0) {
        RecomposeScope recomposeScope_BOUNDARY;
        if (!this.IsEnabledMessage || (recomposeScope_BOUNDARY = p0._BOUNDARY()) == null) {
            return;
        }
        p0.ColorUtils(recomposeScope_BOUNDARY);
        if (ComposableLambdaKt.FlutterError(this.FlutterError, recomposeScope_BOUNDARY)) {
            this.FlutterError = recomposeScope_BOUNDARY;
            return;
        }
        List<RecomposeScope> list = this.ColorUtils;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.ColorUtils = arrayList;
            arrayList.add(recomposeScope_BOUNDARY);
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (ComposableLambdaKt.FlutterError(list.get(i), recomposeScope_BOUNDARY)) {
                list.set(i, recomposeScope_BOUNDARY);
                return;
            }
        }
        list.add(recomposeScope_BOUNDARY);
    }

    public final Object IsEnabledMessage(final Object p0, Composer p1, final int p2) {
        Composer composerFlutterError = p1.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(1) : ComposableLambdaKt.IsEnabledMessageCompanion(1);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 3)).invoke(p0, composerFlutterError, Integer.valueOf(iColorUtilsCompanion | p2));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessage(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer, int i) {
                    ComposableLambdaImpl.this.IsEnabledMessage(p0, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p2) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object FlutterError(final Object p0, final Object p1, Composer p2, final int p3) {
        Composer composerFlutterError = p2.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(2) : ComposableLambdaKt.IsEnabledMessageCompanion(2);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function4) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 4)).invoke(p0, p1, composerFlutterError, Integer.valueOf(iColorUtilsCompanion | p3));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessage(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer, int i) {
                    ComposableLambdaImpl.this.FlutterError(p0, p1, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p3) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object FlutterError(final Object p0, final Object p1, final Object p2, Composer p3, final int p4) {
        Composer composerFlutterError = p3.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(3) : ComposableLambdaKt.IsEnabledMessageCompanion(3);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function5) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 5)).invoke(p0, p1, p2, composerFlutterError, Integer.valueOf(iColorUtilsCompanion | p4));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.FlutterError(p0, p1, p2, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p4) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object FlutterError(final Object p0, final Object p1, final Object p2, final Object p3, Composer p4, final int p5) {
        Composer composerFlutterError = p4.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(4) : ComposableLambdaKt.IsEnabledMessageCompanion(4);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function6) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 6)).invoke(p0, p1, p2, p3, composerFlutterError, Integer.valueOf(iColorUtilsCompanion | p5));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.FlutterError(p0, p1, p2, p3, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p5) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object IsEnabledMessage(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, Composer p5, final int p6) {
        Composer composerFlutterError = p5.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(5) : ComposableLambdaKt.IsEnabledMessageCompanion(5);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function7) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 7)).invoke(p0, p1, p2, p3, p4, composerFlutterError, Integer.valueOf(p6 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.5
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtils(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer, int i) {
                    ComposableLambdaImpl.this.IsEnabledMessage(p0, p1, p2, p3, p4, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p6) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object ColorUtils(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, Composer p6, final int p7) {
        Composer composerFlutterError = p6.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(6) : ComposableLambdaKt.IsEnabledMessageCompanion(6);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function8) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 8)).invoke(p0, p1, p2, p3, p4, p5, composerFlutterError, Integer.valueOf(p7 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.6
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.ColorUtils(p0, p1, p2, p3, p4, p5, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p7) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object ColorUtils(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, Composer p7, final int p8) {
        Composer composerFlutterError = p7.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(7) : ComposableLambdaKt.IsEnabledMessageCompanion(7);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function9) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 9)).invoke(p0, p1, p2, p3, p4, p5, p6, composerFlutterError, Integer.valueOf(p8 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.7
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessage(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer, int i) {
                    ComposableLambdaImpl.this.ColorUtils(p0, p1, p2, p3, p4, p5, p6, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p8) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object ColorUtils(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, Composer p8, final int p9) {
        Composer composerFlutterError = p8.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(8) : ComposableLambdaKt.IsEnabledMessageCompanion(8);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function10) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 10)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, composerFlutterError, Integer.valueOf(p9 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.8
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessageCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.ColorUtils(p0, p1, p2, p3, p4, p5, p6, p7, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p9) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object IsEnabledMessageCompanion(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, Composer p9, final int p10) {
        Composer composerFlutterError = p9.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(9) : ComposableLambdaKt.IsEnabledMessageCompanion(9);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function11) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 11)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, composerFlutterError, Integer.valueOf(p10 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.9
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessage(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer, int i) {
                    ComposableLambdaImpl.this.IsEnabledMessageCompanion(p0, p1, p2, p3, p4, p5, p6, p7, p8, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p10) | 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object IsEnabledMessageCompanion(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, Composer p10, final int p11, int p12) {
        Composer composerFlutterError = p10.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(10) : ComposableLambdaKt.IsEnabledMessageCompanion(10);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function13) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 13)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, composerFlutterError, Integer.valueOf(p11), Integer.valueOf(p12 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.10
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessageCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer, int i) {
                    ComposableLambdaImpl composableLambdaImpl = ComposableLambdaImpl.this;
                    Object obj2 = p0;
                    Object obj3 = p1;
                    Object obj4 = p2;
                    Object obj5 = p3;
                    Object obj6 = p4;
                    Object obj7 = p5;
                    Object obj8 = p6;
                    Object obj9 = p7;
                    Object obj10 = p8;
                    Object obj11 = p9;
                    int i2 = p11;
                    composableLambdaImpl.IsEnabledMessageCompanion(obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, composer, i2 | 1, i2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object FlutterError(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, Composer p11, final int p12, final int p13) {
        Composer composerFlutterError = p11.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(11) : ComposableLambdaKt.IsEnabledMessageCompanion(11);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function14) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 14)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, composerFlutterError, Integer.valueOf(p12), Integer.valueOf(p13 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.11
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessage(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer, int i) {
                    ComposableLambdaImpl composableLambdaImpl = ComposableLambdaImpl.this;
                    Object obj2 = p0;
                    Object obj3 = p1;
                    Object obj4 = p2;
                    Object obj5 = p3;
                    Object obj6 = p4;
                    Object obj7 = p5;
                    Object obj8 = p6;
                    Object obj9 = p7;
                    Object obj10 = p8;
                    Object obj11 = p9;
                    Object obj12 = p10;
                    int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(p12);
                    composableLambdaImpl.FlutterError(obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, composer, iIsEnabledMessageCompanion | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p13));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object ColorUtilsCompanion(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, Composer p12, final int p13, final int p14) {
        Composer composerFlutterError = p12.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(12) : ComposableLambdaKt.IsEnabledMessageCompanion(12);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function15) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 15)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, composerFlutterError, Integer.valueOf(p13), Integer.valueOf(p14 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.12
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtils(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer, int i) {
                    ComposableLambdaImpl composableLambdaImpl = ComposableLambdaImpl.this;
                    Object obj2 = p0;
                    Object obj3 = p1;
                    Object obj4 = p2;
                    Object obj5 = p3;
                    Object obj6 = p4;
                    Object obj7 = p5;
                    Object obj8 = p6;
                    Object obj9 = p7;
                    Object obj10 = p8;
                    Object obj11 = p9;
                    Object obj12 = p10;
                    Object obj13 = p11;
                    int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(p13);
                    composableLambdaImpl.ColorUtilsCompanion(obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, composer, iIsEnabledMessageCompanion | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p14));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object ColorUtilsCompanion(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, final Object p12, Composer p13, final int p14, final int p15) {
        Composer composerFlutterError = p13.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(13) : ComposableLambdaKt.IsEnabledMessageCompanion(13);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function16) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 16)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, composerFlutterError, Integer.valueOf(p14), Integer.valueOf(p15 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.13
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtils(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer, int i) {
                    ComposableLambdaImpl.this.ColorUtilsCompanion(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p14) | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p15));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object FlutterError(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, final Object p12, final Object p13, Composer p14, final int p15, final int p16) {
        Composer composerFlutterError = p14.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(14) : ComposableLambdaKt.IsEnabledMessageCompanion(14);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function17) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 17)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, composerFlutterError, Integer.valueOf(p15), Integer.valueOf(p16 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.14
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtils(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer, int i) {
                    ComposableLambdaImpl.this.FlutterError(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p15) | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p16));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object IsEnabledMessage(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, final Object p12, final Object p13, final Object p14, Composer p15, final int p16, final int p17) {
        Composer composerFlutterError = p15.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(15) : ComposableLambdaKt.IsEnabledMessageCompanion(15);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function18) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 18)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, composerFlutterError, Integer.valueOf(p16), Integer.valueOf(p17 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.15
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.IsEnabledMessage(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p16) | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p17));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object IsEnabledMessageCompanion(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, final Object p12, final Object p13, final Object p14, final Object p15, Composer p16, final int p17, final int p18) {
        Composer composerFlutterError = p16.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(16) : ComposableLambdaKt.IsEnabledMessageCompanion(16);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function19) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 19)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, composerFlutterError, Integer.valueOf(p17), Integer.valueOf(p18 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.16
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.IsEnabledMessageCompanion(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p17) | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p18));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object FlutterError(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, final Object p12, final Object p13, final Object p14, final Object p15, final Object p16, Composer p17, final int p18, final int p19) {
        Composer composerFlutterError = p17.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(17) : ComposableLambdaKt.IsEnabledMessageCompanion(17);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function20) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 20)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, composerFlutterError, Integer.valueOf(p18), Integer.valueOf(p19 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.17
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.FlutterError(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p18) | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p19));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    public final Object IsEnabledMessage(final Object p0, final Object p1, final Object p2, final Object p3, final Object p4, final Object p5, final Object p6, final Object p7, final Object p8, final Object p9, final Object p10, final Object p11, final Object p12, final Object p13, final Object p14, final Object p15, final Object p16, final Object p17, Composer p18, final int p19, final int p20) {
        Composer composerFlutterError = p18.FlutterError(this.IsEnabledMessageCompanion);
        ColorUtilsCompanion(composerFlutterError);
        int iColorUtilsCompanion = composerFlutterError.IsEnabledMessageCompanion(this) ? ComposableLambdaKt.ColorUtilsCompanion(18) : ComposableLambdaKt.IsEnabledMessageCompanion(18);
        Object obj = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object objInvoke = ((Function21) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 21)).invoke(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, composerFlutterError, Integer.valueOf(p19), Integer.valueOf(p20 | iColorUtilsCompanion));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl.invoke.18
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    ColorUtilsCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer, int i) {
                    ComposableLambdaImpl.this.IsEnabledMessage(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, composer, RecomposeScopeImplKt.IsEnabledMessageCompanion(p19) | 1, RecomposeScopeImplKt.IsEnabledMessageCompanion(p20));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }
}
