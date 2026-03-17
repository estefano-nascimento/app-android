package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.bits.PrimitiveArraysJvmKt;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\u001a+\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000f\u001a-\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00102\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0011\u001a-\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0013\u001a-\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00142\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0015\u001a-\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0017\u001a-\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00182\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0019\u001a0\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001a2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u000f\u001a0\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u0015\u001a0\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001e2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b\u001f\u0010\u0017\u001a0\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020 2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b!\u0010\u0019\u001a0\u0010\n\u001a\u00020\b*\u00020\"2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0087\b¢\u0006\u0004\b\n\u0010#\u001a\u0011\u0010%\u001a\u00020$*\u00020\u0000¢\u0006\u0004\b%\u0010&\u001a\u0014\u0010%\u001a\u00020$*\u00020\"H\u0087\b¢\u0006\u0004\b%\u0010'\u001a^\u0010/\u001a\u00028\u0000\"\u0004\b\u0000\u0010(*\u00020\u00002\u0006\u0010)\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\"\u0010\u0004\u001a\u001e\u0012\t\u0012\u00070-¢\u0006\u0002\b.\u0012\t\u0012\u00070\b¢\u0006\u0002\b.\u0012\u0004\u0012\u00028\u00000,H\u0080\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001¢\u0006\u0004\b/\u00100\u001a\u0011\u00102\u001a\u000201*\u00020\u0000¢\u0006\u0004\b2\u00103\u001a\u0014\u00102\u001a\u000201*\u00020\"H\u0087\b¢\u0006\u0004\b2\u00104\u001a#\u00105\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u0010\u000b\u001a-\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u00106\u001a-\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00102\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u00107\u001a-\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u00108\u001a-\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00142\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u00109\u001a-\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u0010:\u001a-\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00182\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b5\u0010;\u001a0\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001a2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b<\u00106\u001a0\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b=\u00109\u001a0\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001e2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b>\u0010:\u001a0\u00105\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020 2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\b?\u0010;\u001a0\u00105\u001a\u00020\u0003*\u00020\"2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0087\b¢\u0006\u0004\b5\u0010@\u001a\u0011\u0010A\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\bA\u0010B\u001a\u0014\u0010A\u001a\u00020\b*\u00020\"H\u0087\b¢\u0006\u0004\bA\u0010C\u001a\u0011\u0010E\u001a\u00020D*\u00020\u0000¢\u0006\u0004\bE\u0010F\u001a\u0014\u0010E\u001a\u00020D*\u00020\"H\u0087\b¢\u0006\u0004\bE\u0010G\u001a\u0011\u0010I\u001a\u00020H*\u00020\u0000¢\u0006\u0004\bI\u0010J\u001a\u0014\u0010I\u001a\u00020H*\u00020\"H\u0087\b¢\u0006\u0004\bI\u0010K\u001a\u0014\u0010M\u001a\u00020L*\u00020\u0000ø\u0001\u0001¢\u0006\u0004\bM\u0010N\u001a\u0017\u0010M\u001a\u00020L*\u00020\"H\u0087\bø\u0001\u0001¢\u0006\u0004\bM\u0010O\u001a\u0014\u0010Q\u001a\u00020P*\u00020\u0000ø\u0001\u0001¢\u0006\u0004\bQ\u0010B\u001a\u0017\u0010Q\u001a\u00020P*\u00020\"H\u0087\bø\u0001\u0001¢\u0006\u0004\bQ\u0010C\u001a\u0014\u0010S\u001a\u00020R*\u00020\u0000ø\u0001\u0001¢\u0006\u0004\bS\u0010F\u001a\u0017\u0010S\u001a\u00020R*\u00020\"H\u0087\bø\u0001\u0001¢\u0006\u0004\bS\u0010G\u001a\u0014\u0010U\u001a\u00020T*\u00020\u0000ø\u0001\u0001¢\u0006\u0004\bU\u0010J\u001a\u0017\u0010U\u001a\u00020T*\u00020\"H\u0087\bø\u0001\u0001¢\u0006\u0004\bU\u0010K\u001a\u0019\u0010W\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020$¢\u0006\u0004\bW\u0010X\u001a\u001c\u0010W\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020$H\u0087\b¢\u0006\u0004\bW\u0010Y\u001aX\u0010Z\u001a\u00020\u0003*\u00020\u00002\u0006\u0010)\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\"\u0010\u0004\u001a\u001e\u0012\t\u0012\u00070-¢\u0006\u0002\b.\u0012\t\u0012\u00070\b¢\u0006\u0002\b.\u0012\u0004\u0012\u00020\u00030,H\u0080\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001¢\u0006\u0004\bZ\u0010[\u001a\u0019\u0010\\\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u000201¢\u0006\u0004\b\\\u0010]\u001a\u001c\u0010\\\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u000201H\u0087\b¢\u0006\u0004\b\\\u0010^\u001a\u0019\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010_\u001a\u00020\u0000¢\u0006\u0004\b`\u0010a\u001a!\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010_\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u0010b\u001a-\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u00106\u001a-\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u00102\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u00107\u001a-\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u00108\u001a-\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u00142\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u00109\u001a-\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u0010:\u001a-\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u00182\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b`\u0010;\u001a0\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u001a2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\bd\u00106\u001a0\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\be\u00109\u001a0\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020\u001e2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\bf\u0010:\u001a0\u0010`\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020 2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bø\u0001\u0001¢\u0006\u0004\bg\u0010;\u001a0\u0010`\u001a\u00020\u0003*\u00020\"2\u0006\u0010c\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0087\b¢\u0006\u0004\b`\u0010@\u001a\u0019\u0010h\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020\b¢\u0006\u0004\bh\u0010i\u001a\u001c\u0010h\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020\bH\u0087\b¢\u0006\u0004\bh\u0010j\u001a\u0019\u0010k\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020D¢\u0006\u0004\bk\u0010l\u001a\u001c\u0010k\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020DH\u0087\b¢\u0006\u0004\bk\u0010m\u001a\u0019\u0010n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020H¢\u0006\u0004\bn\u0010o\u001a\u001c\u0010n\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020HH\u0087\b¢\u0006\u0004\bn\u0010p\u001a\u001c\u0010s\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020Lø\u0001\u0001¢\u0006\u0004\bq\u0010r\u001a\u001e\u0010s\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020LH\u0007ø\u0001\u0001¢\u0006\u0004\bt\u0010u\u001a\u001c\u0010w\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020Pø\u0001\u0001¢\u0006\u0004\bv\u0010i\u001a\u001f\u0010w\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020PH\u0087\bø\u0001\u0001¢\u0006\u0004\bx\u0010j\u001a\u001c\u0010z\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020Rø\u0001\u0001¢\u0006\u0004\by\u0010l\u001a\u001f\u0010z\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020RH\u0087\bø\u0001\u0001¢\u0006\u0004\b{\u0010m\u001a\u001c\u0010}\u001a\u00020\u0003*\u00020\u00002\u0006\u0010V\u001a\u00020Tø\u0001\u0001¢\u0006\u0004\b|\u0010o\u001a\u001f\u0010}\u001a\u00020\u0003*\u00020\"2\u0006\u0010V\u001a\u00020TH\u0087\bø\u0001\u0001¢\u0006\u0004\b~\u0010p\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "Lkotlin/Function1;", "", "", "block", "forEach", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;)V", "dst", "", "length", "readAvailable", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)I", "", FirebaseAnalytics.Param.DESTINATION, "offset", "(Lio/ktor/utils/io/core/Buffer;[BII)I", "", "(Lio/ktor/utils/io/core/Buffer;[DII)I", "", "(Lio/ktor/utils/io/core/Buffer;[FII)I", "", "(Lio/ktor/utils/io/core/Buffer;[III)I", "", "(Lio/ktor/utils/io/core/Buffer;[JII)I", "", "(Lio/ktor/utils/io/core/Buffer;[SII)I", "Lkotlin/UByteArray;", "readAvailable-mPGAOow", "Lkotlin/UIntArray;", "readAvailable-uM_xt_c", "Lkotlin/ULongArray;", "readAvailable-eOostTs", "Lkotlin/UShortArray;", "readAvailable-d1ESLyo", "Lio/ktor/utils/io/core/IoBuffer;", "(Lio/ktor/utils/io/core/IoBuffer;[BII)I", "", "readDouble", "(Lio/ktor/utils/io/core/Buffer;)D", "(Lio/ktor/utils/io/core/IoBuffer;)D", CoreConstants.Wrapper.Type.REACT_NATIVE, ContentDisposition.Parameters.Size, "", "name", "Lkotlin/Function2;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "readExact", "(Lio/ktor/utils/io/core/Buffer;ILjava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "", "readFloat", "(Lio/ktor/utils/io/core/Buffer;)F", "(Lio/ktor/utils/io/core/IoBuffer;)F", "readFully", "(Lio/ktor/utils/io/core/Buffer;[BII)V", "(Lio/ktor/utils/io/core/Buffer;[DII)V", "(Lio/ktor/utils/io/core/Buffer;[FII)V", "(Lio/ktor/utils/io/core/Buffer;[III)V", "(Lio/ktor/utils/io/core/Buffer;[JII)V", "(Lio/ktor/utils/io/core/Buffer;[SII)V", "readFully-mPGAOow", "readFully-uM_xt_c", "readFully-eOostTs", "readFully-d1ESLyo", "(Lio/ktor/utils/io/core/IoBuffer;[BII)V", "readInt", "(Lio/ktor/utils/io/core/Buffer;)I", "(Lio/ktor/utils/io/core/IoBuffer;)I", "", "readLong", "(Lio/ktor/utils/io/core/Buffer;)J", "(Lio/ktor/utils/io/core/IoBuffer;)J", "", "readShort", "(Lio/ktor/utils/io/core/Buffer;)S", "(Lio/ktor/utils/io/core/IoBuffer;)S", "Lkotlin/UByte;", "readUByte", "(Lio/ktor/utils/io/core/Buffer;)B", "(Lio/ktor/utils/io/core/IoBuffer;)B", "Lkotlin/UInt;", "readUInt", "Lkotlin/ULong;", "readULong", "Lkotlin/UShort;", "readUShort", "value", "writeDouble", "(Lio/ktor/utils/io/core/Buffer;D)V", "(Lio/ktor/utils/io/core/IoBuffer;D)V", "writeExact", "(Lio/ktor/utils/io/core/Buffer;ILjava/lang/String;Lkotlin/jvm/functions/Function2;)V", "writeFloat", "(Lio/ktor/utils/io/core/Buffer;F)V", "(Lio/ktor/utils/io/core/IoBuffer;F)V", "src", "writeFully", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;)V", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)V", "source", "writeFully-mPGAOow", "writeFully-uM_xt_c", "writeFully-eOostTs", "writeFully-d1ESLyo", "writeInt", "(Lio/ktor/utils/io/core/Buffer;I)V", "(Lio/ktor/utils/io/core/IoBuffer;I)V", "writeLong", "(Lio/ktor/utils/io/core/Buffer;J)V", "(Lio/ktor/utils/io/core/IoBuffer;J)V", "writeShort", "(Lio/ktor/utils/io/core/Buffer;S)V", "(Lio/ktor/utils/io/core/IoBuffer;S)V", "writeUByte-Nf7JEWI", "(Lio/ktor/utils/io/core/Buffer;B)V", "writeUByte", "writeUByte-Bde3r5E", "(Lio/ktor/utils/io/core/IoBuffer;B)V", "writeUInt-_mVlKAM", "writeUInt", "writeUInt-WnNSA2s", "writeULong-Zrk_yTk", "writeULong", "writeULong-cJ4FwcA", "writeUShort-YTqlC3I", "writeUShort", "writeUShort-kYKMprU"}, k = 2, mv = {1, 4, 1})
public final class BufferPrimitivesKt {
    public static final byte readUByte(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return UByte.m1890constructorimpl(buffer.readByte());
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final byte readUByte(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readUByte((Buffer) ioBuffer);
    }

    /* JADX INFO: renamed from: writeUByte-Nf7JEWI */
    public static final void m1776writeUByteNf7JEWI(Buffer buffer, byte b) {
        Intrinsics.checkNotNullParameter(buffer, "");
        buffer.writeByte(b);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    /* JADX INFO: renamed from: writeUByte-Bde3r5E */
    public static final void m1775writeUByteBde3r5E(IoBuffer ioBuffer, byte b) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        m1776writeUByteNf7JEWI(ioBuffer, b);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final short readShort(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readShort((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final short readUShort(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readUShort((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final int readInt(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readInt((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final int readUInt(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readUInt((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final long readLong(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readLong((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final long readULong(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readULong((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final float readFloat(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readFloat((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final double readDouble(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return readDouble((Buffer) ioBuffer);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    public static final void writeShort(IoBuffer ioBuffer, short s) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        writeShort((Buffer) ioBuffer, s);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    /* JADX INFO: renamed from: writeUShort-kYKMprU */
    public static final void m1782writeUShortkYKMprU(IoBuffer ioBuffer, short s) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        m1781writeUShortYTqlC3I(ioBuffer, s);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    public static final void writeInt(IoBuffer ioBuffer, int i) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        writeInt((Buffer) ioBuffer, i);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    /* JADX INFO: renamed from: writeUInt-WnNSA2s */
    public static final void m1777writeUIntWnNSA2s(IoBuffer ioBuffer, int i) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        m1778writeUInt_mVlKAM(ioBuffer, i);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    public static final void writeLong(IoBuffer ioBuffer, long j) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        writeLong((Buffer) ioBuffer, j);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    /* JADX INFO: renamed from: writeULong-cJ4FwcA */
    public static final void m1780writeULongcJ4FwcA(IoBuffer ioBuffer, long j) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        m1779writeULongZrk_yTk(ioBuffer, j);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    public static final void writeFloat(IoBuffer ioBuffer, float f) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        writeFloat((Buffer) ioBuffer, f);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    public static final void writeDouble(IoBuffer ioBuffer, double d) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        writeDouble((Buffer) ioBuffer, d);
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        readFully(buffer, bArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(IoBuffer ioBuffer, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        readFully((Buffer) ioBuffer, bArr, i, i2);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final void readFully(IoBuffer ioBuffer, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        readFully((Buffer) ioBuffer, bArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-mPGAOow$default */
    public static /* synthetic */ void m1764readFullymPGAOow$default(Buffer buffer, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i;
        }
        m1763readFullymPGAOow(buffer, bArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-mPGAOow */
    public static final void m1763readFullymPGAOow(Buffer buffer, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        readFully(buffer, bArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(buffer, bArr, i, i2);
    }

    public static final int readAvailable(Buffer buffer, final byte[] bArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 >= 0) {
            if (i + i2 > bArr.length) {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$3
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        StringBuilder sb = new StringBuilder("offset + length should be less than the destination size: ");
                        sb.append(i);
                        sb.append(" + ");
                        sb.append(i2);
                        sb.append(" > ");
                        sb.append(bArr.length);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
            if (buffer.getWritePosition() <= buffer.getReadPosition()) {
                return -1;
            }
            int iMin = Math.min(i2, buffer.getWritePosition() - buffer.getReadPosition());
            readFully(buffer, bArr, i, iMin);
            return iMin;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$2
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ int readAvailable$default(IoBuffer ioBuffer, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        return readAvailable((Buffer) ioBuffer, bArr, i, i2);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Input instead.")
    public static final int readAvailable(IoBuffer ioBuffer, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        return readAvailable((Buffer) ioBuffer, bArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailable-mPGAOow$default */
    public static /* synthetic */ int m1756readAvailablemPGAOow$default(Buffer buffer, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i;
        }
        return m1755readAvailablemPGAOow(buffer, bArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailable-mPGAOow */
    public static final int m1755readAvailablemPGAOow(Buffer buffer, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        return readAvailable(buffer, bArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Buffer buffer, byte[] bArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        writeFully(buffer, bArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(IoBuffer ioBuffer, byte[] bArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        writeFully((Buffer) ioBuffer, bArr, i, i2);
    }

    @Deprecated(message = "IoBuffer is deprecated. Use Memory or Output instead.")
    public static final void writeFully(IoBuffer ioBuffer, byte[] bArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        writeFully((Buffer) ioBuffer, bArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-mPGAOow$default */
    public static /* synthetic */ void m1772writeFullymPGAOow$default(Buffer buffer, byte[] bArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i;
        }
        m1771writeFullymPGAOow(buffer, bArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-mPGAOow */
    public static final void m1771writeFullymPGAOow(Buffer buffer, byte[] bArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        writeFully(buffer, bArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        readFully(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-d1ESLyo$default */
    public static /* synthetic */ void m1760readFullyd1ESLyo$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        m1759readFullyd1ESLyo(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-d1ESLyo */
    public static final void m1759readFullyd1ESLyo(Buffer buffer, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        readFully(buffer, sArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        return readAvailable(buffer, sArr, i, i2);
    }

    public static final int readAvailable(Buffer buffer, final short[] sArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$4
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 >= 0) {
            if (i + i2 > sArr.length) {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$6
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        StringBuilder sb = new StringBuilder("offset + length should be less than the destination size: ");
                        sb.append(i);
                        sb.append(" + ");
                        sb.append(i2);
                        sb.append(" > ");
                        sb.append(sArr.length);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
            if (buffer.getWritePosition() <= buffer.getReadPosition()) {
                return -1;
            }
            int iMin = Math.min(i2 / 2, buffer.getWritePosition() - buffer.getReadPosition());
            readFully(buffer, sArr, i, iMin);
            return iMin;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$5
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: readAvailable-d1ESLyo$default */
    public static /* synthetic */ int m1752readAvailabled1ESLyo$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        return m1751readAvailabled1ESLyo(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailable-d1ESLyo */
    public static final int m1751readAvailabled1ESLyo(Buffer buffer, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        return readAvailable(buffer, sArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        writeFully(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-d1ESLyo$default */
    public static /* synthetic */ void m1768writeFullyd1ESLyo$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        m1767writeFullyd1ESLyo(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-d1ESLyo */
    public static final void m1767writeFullyd1ESLyo(Buffer buffer, short[] sArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        writeFully(buffer, sArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        readFully(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-uM_xt_c$default */
    public static /* synthetic */ void m1766readFullyuM_xt_c$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        m1765readFullyuM_xt_c(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-uM_xt_c */
    public static final void m1765readFullyuM_xt_c(Buffer buffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        readFully(buffer, iArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        return readAvailable(buffer, iArr, i, i2);
    }

    public static final int readAvailable(Buffer buffer, final int[] iArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$7
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 >= 0) {
            if (i + i2 > iArr.length) {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$9
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        StringBuilder sb = new StringBuilder("offset + length should be less than the destination size: ");
                        sb.append(i);
                        sb.append(" + ");
                        sb.append(i2);
                        sb.append(" > ");
                        sb.append(iArr.length);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
            if (buffer.getWritePosition() <= buffer.getReadPosition()) {
                return -1;
            }
            int iMin = Math.min(i2 / 4, buffer.getWritePosition() - buffer.getReadPosition());
            readFully(buffer, iArr, i, iMin);
            return iMin;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$8
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: readAvailable-uM_xt_c$default */
    public static /* synthetic */ int m1758readAvailableuM_xt_c$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        return m1757readAvailableuM_xt_c(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailable-uM_xt_c */
    public static final int m1757readAvailableuM_xt_c(Buffer buffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        return readAvailable(buffer, iArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        writeFully(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-uM_xt_c$default */
    public static /* synthetic */ void m1774writeFullyuM_xt_c$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        m1773writeFullyuM_xt_c(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-uM_xt_c */
    public static final void m1773writeFullyuM_xt_c(Buffer buffer, int[] iArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        writeFully(buffer, iArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        readFully(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-eOostTs$default */
    public static /* synthetic */ void m1762readFullyeOostTs$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        m1761readFullyeOostTs(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-eOostTs */
    public static final void m1761readFullyeOostTs(Buffer buffer, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        readFully(buffer, jArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        return readAvailable(buffer, jArr, i, i2);
    }

    public static final int readAvailable(Buffer buffer, final long[] jArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$10
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 >= 0) {
            if (i + i2 > jArr.length) {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$12
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        StringBuilder sb = new StringBuilder("offset + length should be less than the destination size: ");
                        sb.append(i);
                        sb.append(" + ");
                        sb.append(i2);
                        sb.append(" > ");
                        sb.append(jArr.length);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
            if (buffer.getWritePosition() <= buffer.getReadPosition()) {
                return -1;
            }
            int iMin = Math.min(i2 / 8, buffer.getWritePosition() - buffer.getReadPosition());
            readFully(buffer, jArr, i, iMin);
            return iMin;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$11
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: readAvailable-eOostTs$default */
    public static /* synthetic */ int m1754readAvailableeOostTs$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        return m1753readAvailableeOostTs(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailable-eOostTs */
    public static final int m1753readAvailableeOostTs(Buffer buffer, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        return readAvailable(buffer, jArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        writeFully(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-eOostTs$default */
    public static /* synthetic */ void m1770writeFullyeOostTs$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        m1769writeFullyeOostTs(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-eOostTs */
    public static final void m1769writeFullyeOostTs(Buffer buffer, long[] jArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        writeFully(buffer, jArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        readFully(buffer, fArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        return readAvailable(buffer, fArr, i, i2);
    }

    public static final int readAvailable(Buffer buffer, final float[] fArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$13
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 >= 0) {
            if (i + i2 > fArr.length) {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$15
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        StringBuilder sb = new StringBuilder("offset + length should be less than the destination size: ");
                        sb.append(i);
                        sb.append(" + ");
                        sb.append(i2);
                        sb.append(" > ");
                        sb.append(fArr.length);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
            if (buffer.getWritePosition() <= buffer.getReadPosition()) {
                return -1;
            }
            int iMin = Math.min(i2 / 4, buffer.getWritePosition() - buffer.getReadPosition());
            readFully(buffer, fArr, i, iMin);
            return iMin;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$14
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void writeFully$default(Buffer buffer, float[] fArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        writeFully(buffer, fArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        readFully(buffer, dArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        return readAvailable(buffer, dArr, i, i2);
    }

    public static final int readAvailable(Buffer buffer, final double[] dArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$16
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 >= 0) {
            if (i + i2 > dArr.length) {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$18
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        StringBuilder sb = new StringBuilder("offset + length should be less than the destination size: ");
                        sb.append(i);
                        sb.append(" + ");
                        sb.append(i2);
                        sb.append(" > ");
                        sb.append(dArr.length);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
            if (buffer.getWritePosition() <= buffer.getReadPosition()) {
                return -1;
            }
            int iMin = Math.min(i2 / 8, buffer.getWritePosition() - buffer.getReadPosition());
            readFully(buffer, dArr, i, iMin);
            return iMin;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$require$17
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void writeFully$default(Buffer buffer, double[] dArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        writeFully(buffer, dArr, i, i2);
    }

    public static final <R> R readExact(Buffer buffer, final int i, final String str, final Function2<? super Memory, ? super Integer, ? extends R> function2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function2, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i) {
            objectRef.element = function2.invoke(Memory.m1592boximpl(memory), Integer.valueOf(readPosition));
            buffer.discardExact(i);
            return (R) objectRef.element;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readExact$$inlined$read$lambda$17
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    @ExperimentalIoApi
    public static final void forEach(Buffer buffer, Function1<? super Byte, Unit> function1) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        for (int i = readPosition; i < writePosition; i++) {
            function1.invoke(Byte.valueOf(memory.get(i)));
        }
        buffer.discardExact(writePosition - readPosition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Short] */
    public static final short readShort(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 2;
        if (buffer.getWritePosition() - readPosition < 2) {
            final String str = "short integer";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readShort$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = Short.valueOf(memory.getShort(readPosition));
        buffer.discardExact(2);
        return ((Number) objectRef.element).shortValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.UShort] */
    public static final short readUShort(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 2;
        if (buffer.getWritePosition() - readPosition < 2) {
            final String str = "short unsigned integer";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readUShort$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = UShort.m2151boximpl(UShort.m2157constructorimpl(memory.getShort(readPosition)));
        buffer.discardExact(2);
        return ((UShort) objectRef.element).getData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Integer] */
    public static final int readInt(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 4;
        if (buffer.getWritePosition() - readPosition < 4) {
            final String str = "regular integer";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readInt$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = Integer.valueOf(memory.getInt(readPosition));
        buffer.discardExact(4);
        return ((Number) objectRef.element).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.UInt] */
    public static final int readUInt(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 4;
        if (buffer.getWritePosition() - readPosition < 4) {
            final String str = "regular unsigned integer";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readUInt$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = UInt.m1965boximpl(UInt.m1971constructorimpl(memory.getInt(readPosition)));
        buffer.discardExact(4);
        return ((UInt) objectRef.element).getData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Long] */
    public static final long readLong(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 8;
        if (buffer.getWritePosition() - readPosition < 8) {
            final String str = "long integer";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readLong$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = Long.valueOf(memory.getLong(readPosition));
        buffer.discardExact(8);
        return ((Number) objectRef.element).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.ULong] */
    public static final long readULong(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 8;
        if (buffer.getWritePosition() - readPosition < 8) {
            final String str = "long unsigned integer";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readULong$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = ULong.m2044boximpl(ULong.m2050constructorimpl(memory.getLong(readPosition)));
        buffer.discardExact(8);
        return ((ULong) objectRef.element).getData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Float] */
    public static final float readFloat(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 4;
        if (buffer.getWritePosition() - readPosition < 4) {
            final String str = "floating point number";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFloat$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = Float.valueOf(memory.getFloat(readPosition));
        buffer.discardExact(4);
        return ((Number) objectRef.element).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Double] */
    public static final double readDouble(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        final int i = 8;
        if (buffer.getWritePosition() - readPosition < 8) {
            final String str = "long floating point number";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readDouble$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        objectRef.element = Double.valueOf(memory.getDouble(readPosition));
        buffer.discardExact(8);
        return ((Number) objectRef.element).doubleValue();
    }

    public static final void writeShort(Buffer buffer, short s) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 2) {
            throw new InsufficientSpaceException("short integer", 2, limit);
        }
        memory.putShort(writePosition, s);
        buffer.commitWritten(2);
    }

    /* JADX INFO: renamed from: writeUShort-YTqlC3I */
    public static final void m1781writeUShortYTqlC3I(Buffer buffer, short s) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 2) {
            throw new InsufficientSpaceException("short unsigned integer", 2, limit);
        }
        memory.putShort(writePosition, s);
        buffer.commitWritten(2);
    }

    public static final void writeInt(Buffer buffer, int i) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 4) {
            throw new InsufficientSpaceException("regular integer", 4, limit);
        }
        memory.putInt(writePosition, i);
        buffer.commitWritten(4);
    }

    /* JADX INFO: renamed from: writeUInt-_mVlKAM */
    public static final void m1778writeUInt_mVlKAM(Buffer buffer, int i) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 4) {
            throw new InsufficientSpaceException("regular unsigned integer", 4, limit);
        }
        memory.putInt(writePosition, i);
        buffer.commitWritten(4);
    }

    public static final void writeLong(Buffer buffer, long j) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 8) {
            throw new InsufficientSpaceException("long integer", 8, limit);
        }
        memory.putLong(writePosition, j);
        buffer.commitWritten(8);
    }

    /* JADX INFO: renamed from: writeULong-Zrk_yTk */
    public static final void m1779writeULongZrk_yTk(Buffer buffer, long j) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 8) {
            throw new InsufficientSpaceException("long unsigned integer", 8, limit);
        }
        memory.putLong(writePosition, j);
        buffer.commitWritten(8);
    }

    public static final void writeFloat(Buffer buffer, float f) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 4) {
            throw new InsufficientSpaceException("floating point number", 4, limit);
        }
        memory.putFloat(writePosition, f);
        buffer.commitWritten(4);
    }

    public static final void writeDouble(Buffer buffer, double d) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 8) {
            throw new InsufficientSpaceException("long floating point number", 8, limit);
        }
        memory.putDouble(writePosition, d);
        buffer.commitWritten(8);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final byte[] bArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition < i2) {
            final String str = "byte array";
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() throws EOFException {
                    StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                    sb.append(str);
                    sb.append(" of size ");
                    sb.append(i2);
                    sb.append('.');
                    throw new EOFException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        MemoryJvmKt.m1610copyToFs5fovk(memory, bArr, readPosition, i2, i);
        objectRef.element = Unit.INSTANCE;
        buffer.discardExact(i2);
        T t = objectRef.element;
    }

    public static final void writeFully(Buffer buffer, byte[] bArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < i2) {
            throw new InsufficientSpaceException("byte array", i2, limit);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i, i2).slice().order(java.nio.ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1594copyTof5Ywojk(Memory.m1593constructorimpl(byteBufferOrder), memory, 0, i2, writePosition);
        buffer.commitWritten(i2);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final short[] sArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        final int i3 = i2 * 2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i3) {
            PrimitiveArraysJvmKt.m1713loadShortArray96Q0Wk8(memory, readPosition, sArr, i, i2);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(i3);
            T t = objectRef.element;
            return;
        }
        final String str = "short integers array";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$2
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i3);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final void writeFully(Buffer buffer, short[] sArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        int i3 = i2 * 2;
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= i3) {
            PrimitiveArraysJvmKt.m1733storeShortArray96Q0Wk8(memory, writePosition, sArr, i, i2);
            buffer.commitWritten(i3);
            return;
        }
        throw new InsufficientSpaceException("short integers array", i3, limit);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final int[] iArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        final int i3 = i2 * 4;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i3) {
            PrimitiveArraysJvmKt.m1705loadIntArrayfL2E08M(memory, readPosition, iArr, i, i2);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(i3);
            T t = objectRef.element;
            return;
        }
        final String str = "integers array";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$3
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i3);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final void writeFully(Buffer buffer, int[] iArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        int i3 = i2 * 4;
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= i3) {
            PrimitiveArraysJvmKt.m1725storeIntArrayfL2E08M(memory, writePosition, iArr, i, i2);
            buffer.commitWritten(i3);
            return;
        }
        throw new InsufficientSpaceException("integers array", i3, limit);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final long[] jArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        final int i3 = i2 * 8;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i3) {
            PrimitiveArraysJvmKt.m1711loadLongArrayv7_xXSA(memory, readPosition, jArr, i, i2);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(i3);
            T t = objectRef.element;
            return;
        }
        final String str = "long integers array";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$4
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i3);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final void writeFully(Buffer buffer, long[] jArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        int i3 = i2 * 8;
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= i3) {
            PrimitiveArraysJvmKt.m1731storeLongArrayv7_xXSA(memory, writePosition, jArr, i, i2);
            buffer.commitWritten(i3);
            return;
        }
        throw new InsufficientSpaceException("long integers array", i3, limit);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final float[] fArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        final int i3 = i2 * 4;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i3) {
            PrimitiveArraysJvmKt.m1701loadFloatArray4iahAcY(memory, readPosition, fArr, i, i2);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(i3);
            T t = objectRef.element;
            return;
        }
        final String str = "floating point numbers array";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$5
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i3);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final void writeFully(Buffer buffer, float[] fArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        int i3 = i2 * 4;
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= i3) {
            PrimitiveArraysJvmKt.m1721storeFloatArray4iahAcY(memory, writePosition, fArr, i, i2);
            buffer.commitWritten(i3);
            return;
        }
        throw new InsufficientSpaceException("floating point numbers array", i3, limit);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlin.Unit] */
    public static final void readFully(Buffer buffer, final double[] dArr, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        final int i3 = i2 * 8;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i3) {
            PrimitiveArraysJvmKt.m1697loadDoubleArrayKUjKYZc(memory, readPosition, dArr, i, i2);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(i3);
            T t = objectRef.element;
            return;
        }
        final String str = "floating point numbers array";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$6
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i3);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static final void writeFully(Buffer buffer, double[] dArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        int i3 = i2 * 8;
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= i3) {
            PrimitiveArraysJvmKt.m1717storeDoubleArrayKUjKYZc(memory, writePosition, dArr, i, i2);
            buffer.commitWritten(i3);
            return;
        }
        throw new InsufficientSpaceException("floating point numbers array", i3, limit);
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [T, kotlin.Unit] */
    public static final int readFully(Buffer buffer, final Buffer buffer2, final int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(buffer2, "");
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i > buffer2.getLimit() - buffer2.getWritePosition()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i) {
            Memory.m1594copyTof5Ywojk(memory, buffer2.getMemory(), readPosition, i, buffer2.getWritePosition());
            buffer2.commitWritten(i);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(i);
            T t = objectRef.element;
            return i;
        }
        final String str = "buffer content";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readFully$$inlined$readExact$7
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(i);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ int readFully$default(Buffer buffer, Buffer buffer2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = buffer2.getLimit() - buffer2.getWritePosition();
        }
        return readFully(buffer, buffer2, i);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, kotlin.Unit] */
    public static final int readAvailable(Buffer buffer, final Buffer buffer2, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(buffer2, "");
        if (buffer.getWritePosition() <= buffer.getReadPosition()) {
            return -1;
        }
        final int iMin = Math.min(buffer2.getLimit() - buffer2.getWritePosition(), Math.min(buffer.getWritePosition() - buffer.getReadPosition(), i));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= iMin) {
            Memory.m1594copyTof5Ywojk(memory, buffer2.getMemory(), readPosition, iMin, buffer2.getWritePosition());
            buffer2.commitWritten(iMin);
            objectRef.element = Unit.INSTANCE;
            buffer.discardExact(iMin);
            T t = objectRef.element;
            return iMin;
        }
        final String str = "buffer content";
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$readAvailable$$inlined$readExact$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() throws EOFException {
                StringBuilder sb = new StringBuilder("Not enough bytes to read a ");
                sb.append(str);
                sb.append(" of size ");
                sb.append(iMin);
                sb.append('.');
                throw new EOFException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ int readAvailable$default(Buffer buffer, Buffer buffer2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = buffer2.getLimit() - buffer2.getWritePosition();
        }
        return readAvailable(buffer, buffer2, i);
    }

    public static final void writeFully(Buffer buffer, Buffer buffer2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(buffer2, "");
        int writePosition = buffer2.getWritePosition() - buffer2.getReadPosition();
        ByteBuffer memory = buffer.getMemory();
        int writePosition2 = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition2;
        if (limit >= writePosition) {
            Memory.m1594copyTof5Ywojk(buffer2.getMemory(), memory, buffer2.getReadPosition(), writePosition, writePosition2);
            buffer2.discardExact(writePosition);
            buffer.commitWritten(writePosition);
            return;
        }
        throw new InsufficientSpaceException("buffer readable content", writePosition, limit);
    }

    public static final void writeFully(final Buffer buffer, final Buffer buffer2, final int i) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(buffer2, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$writeFully$$inlined$require$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("length shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i > buffer2.getWritePosition() - buffer2.getReadPosition()) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$writeFully$$inlined$require$2
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("length shouldn't be greater than the source read remaining: ");
                    sb.append(i);
                    sb.append(" > ");
                    Buffer buffer3 = buffer2;
                    sb.append(buffer3.getWritePosition() - buffer3.getReadPosition());
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i > buffer.getLimit() - buffer.getWritePosition()) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferPrimitivesKt$writeFully$$inlined$require$3
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("length shouldn't be greater than the destination write remaining space: ");
                    sb.append(i);
                    sb.append(" > ");
                    Buffer buffer3 = buffer;
                    sb.append(buffer3.getLimit() - buffer3.getWritePosition());
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit >= i) {
            Memory.m1594copyTof5Ywojk(buffer2.getMemory(), memory, buffer2.getReadPosition(), i, writePosition);
            buffer2.discardExact(i);
            buffer.commitWritten(i);
            return;
        }
        throw new InsufficientSpaceException("buffer readable content", i, limit);
    }

    public static final void writeExact(Buffer buffer, int i, String str, Function2<? super Memory, ? super Integer, Unit> function2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function2, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < i) {
            throw new InsufficientSpaceException(str, i, limit);
        }
        function2.invoke(Memory.m1592boximpl(memory), Integer.valueOf(writePosition));
        buffer.commitWritten(i);
    }
}
