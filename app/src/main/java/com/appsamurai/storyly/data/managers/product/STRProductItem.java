package com.appsamurai.storyly.data.managers.product;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.util.formatter.f;
import com.dynatrace.android.agent.AdkSettings;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\bR\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u0088\u00012\u00020\u0001:\u0004\u0089\u0001\u008a\u0001B\u0085\u0001\u0012\u0006\u00107\u001a\u00020\u000b\u0012\u0006\u00108\u001a\u00020\u000b\u0012\u0006\u00109\u001a\u00020\u000b\u0012\u0006\u0010:\u001a\u00020\u000b\u0012\b\u0010;\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010<\u001a\u00020\"\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010>\u001a\u00020\u000b\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u000100\u0012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020200\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0011¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001BÔ\u0001\b\u0017\u0012\u0007\u0010\u0084\u0001\u001a\u00020 \u0012\b\u00107\u001a\u0004\u0018\u00010\u000b\u0012\b\u00108\u001a\u0004\u0018\u00010\u000b\u0012\b\u00109\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010:\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010;\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010<\u001a\u00020\"\u0012\b\u0010=\u001a\u0004\u0018\u00010\"\u0012\b\u0010>\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u000100\u0012\u000e\u0010@\u001a\n\u0012\u0004\u0012\u000202\u0018\u000100\u0012\b\u0010A\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010B\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010n\u001a\u0004\u0018\u00010 \u0012\b\u0010t\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010w\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010z\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010}\u001a\u0004\u0018\u00010\u000b\u0012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0087\u0001J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJG\u0010&\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b$\u0010%J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010,\u001a\u00020\"HÆ\u0003J\u0012\u0010-\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\b-\u0010.J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u000100HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020200HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0012\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b5\u00106J\u009e\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u000b2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010<\u001a\u00020\"2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010>\u001a\u00020\u000b2\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001002\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u000202002\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\bC\u0010DJ\t\u0010E\u001a\u00020\u000bHÖ\u0001J\t\u0010F\u001a\u00020 HÖ\u0001J\u0013\u0010H\u001a\u00020\u00112\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u00107\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u00108\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010I\u001a\u0004\bN\u0010K\"\u0004\bO\u0010MR\"\u00109\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\"\u0010:\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010I\u001a\u0004\bR\u0010K\"\u0004\bS\u0010MR$\u0010;\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010I\u001a\u0004\bT\u0010K\"\u0004\bU\u0010MR\"\u0010<\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010=\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010[\u001a\u0004\b\\\u0010.\"\u0004\b]\u0010^R\"\u0010>\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010I\u001a\u0004\b_\u0010K\"\u0004\b`\u0010MR*\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR(\u0010@\u001a\b\u0012\u0004\u0012\u000202008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010a\u001a\u0004\bf\u0010c\"\u0004\bg\u0010eR$\u0010A\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010I\u001a\u0004\bh\u0010K\"\u0004\bi\u0010MR$\u0010B\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010j\u001a\u0004\bk\u00106\"\u0004\bl\u0010mR$\u0010n\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR$\u0010t\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bt\u0010I\u001a\u0004\bu\u0010K\"\u0004\bv\u0010MR$\u0010w\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010I\u001a\u0004\bx\u0010K\"\u0004\by\u0010MR$\u0010z\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010I\u001a\u0004\b{\u0010K\"\u0004\b|\u0010MR$\u0010}\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b}\u0010I\u001a\u0004\b~\u0010K\"\u0004\b\u007f\u0010MR\u0018\u0010\u0081\u0001\u001a\u00020\u00118@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0013¨\u0006\u008b\u0001"}, d2 = {"Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self", "Lcom/appsamurai/storyly/config/STRConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "provideFormattedPrice$storyly_release", "(Lcom/appsamurai/storyly/config/STRConfig;)Ljava/lang/String;", "provideFormattedPrice", "provideFormattedSalesPrice$storyly_release", "provideFormattedSalesPrice", "", "hasSpecialPrice$storyly_release", "()Z", "hasSpecialPrice", "item", "isContentSame$storyly_release", "(Lcom/appsamurai/storyly/data/managers/product/STRProductItem;)Z", "isContentSame", "clone$storyly_release", "()Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "clone", "Lkotlinx/serialization/json/JsonObjectBuilder;", "jsonBuilder", "language", "country", "", FirebaseAnalytics.Param.QUANTITY, "", "totalPrice", "serialize$storyly_release", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;)V", "serialize", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Float;", "component8", "", "component9", "Lcom/appsamurai/storyly/data/managers/product/STRProductVariant;", "component10", "component11", "component12", "()Ljava/lang/Boolean;", "productId", "productGroupId", "title", "url", "desc", FirebaseAnalytics.Param.PRICE, "salesPrice", FirebaseAnalytics.Param.CURRENCY, "imageUrls", "variants", "ctaText", "wishlist", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getProductId", "()Ljava/lang/String;", "setProductId", "(Ljava/lang/String;)V", "getProductGroupId", "setProductGroupId", "getTitle", "setTitle", "getUrl", "setUrl", "getDesc", "setDesc", CoreConstants.Wrapper.Type.FLUTTER, "getPrice", "()F", "setPrice", "(F)V", "Ljava/lang/Float;", "getSalesPrice", "setSalesPrice", "(Ljava/lang/Float;)V", "getCurrency", "setCurrency", "Ljava/util/List;", "getImageUrls", "()Ljava/util/List;", "setImageUrls", "(Ljava/util/List;)V", "getVariants", "setVariants", "getCtaText", "setCtaText", "Ljava/lang/Boolean;", "getWishlist", "setWishlist", "(Ljava/lang/Boolean;)V", "accountId", "Ljava/lang/Integer;", "getAccountId$storyly_release", "()Ljava/lang/Integer;", "setAccountId$storyly_release", "(Ljava/lang/Integer;)V", "id", "getId$storyly_release", "setId$storyly_release", "availability", "getAvailability$storyly_release", "setAvailability$storyly_release", "formattedPrice", "getFormattedPrice$storyly_release", "setFormattedPrice$storyly_release", "formattedSalesPrice", "getFormattedSalesPrice$storyly_release", "setFormattedSalesPrice$storyly_release", "isAvailable$storyly_release", "isAvailable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Companion", "a", "b", "storyly_release"}, k = 1, mv = {1, 5, 1})
@Serializable
public final /* data */ class STRProductItem {
    private Integer accountId;
    private String availability;
    private String ctaText;
    private String currency;
    private String desc;
    private String formattedPrice;
    private String formattedSalesPrice;
    private String id;
    private List<String> imageUrls;
    private float price;
    private String productGroupId;
    private String productId;
    private Float salesPrice;
    private String title;
    private String url;
    private List<STRProductVariant> variants;
    private Boolean wishlist;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ STRProductItem(int i, String str, String str2, String str3, String str4, String str5, float f, Float f2, String str6, List list, List list2, String str7, Boolean bool, Integer num, String str8, String str9, String str10, String str11, SerializationConstructorMarker serializationConstructorMarker) {
        if (959 != (i & 959)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 959, a.a.getColorUtilsCompanion());
        }
        this.productId = str;
        this.productGroupId = str2;
        this.title = str3;
        this.url = str4;
        this.desc = str5;
        this.price = f;
        if ((i & 64) == 0) {
            this.salesPrice = null;
        } else {
            this.salesPrice = f2;
        }
        this.currency = str6;
        this.imageUrls = list;
        this.variants = list2;
        if ((i & 1024) == 0) {
            this.ctaText = null;
        } else {
            this.ctaText = str7;
        }
        this.wishlist = (i & 2048) == 0 ? Boolean.FALSE : bool;
        if ((i & 4096) == 0) {
            this.accountId = null;
        } else {
            this.accountId = num;
        }
        if ((i & 8192) == 0) {
            this.id = null;
        } else {
            this.id = str8;
        }
        if ((i & 16384) == 0) {
            this.availability = null;
        } else {
            this.availability = str9;
        }
        if ((32768 & i) == 0) {
            this.formattedPrice = null;
        } else {
            this.formattedPrice = str10;
        }
        if ((i & C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
            this.formattedSalesPrice = null;
        } else {
            this.formattedSalesPrice = str11;
        }
    }

    @JvmStatic
    public static final void write$Self(STRProductItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "");
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(serialDesc, "");
        output.ColorUtils(serialDesc, 0, self.productId);
        output.ColorUtils(serialDesc, 1, self.productGroupId);
        output.ColorUtils(serialDesc, 2, self.title);
        output.ColorUtils(serialDesc, 3, self.url);
        output.ColorUtils(serialDesc, 4, StringSerializer.INSTANCE, self.desc);
        output.ColorUtilsCompanion(serialDesc, 5, self.price);
        if (output.IsEnabledMessage(serialDesc) || self.salesPrice != null) {
            output.ColorUtils(serialDesc, 6, FloatSerializer.INSTANCE, self.salesPrice);
        }
        output.ColorUtils(serialDesc, 7, self.currency);
        output.ColorUtils(serialDesc, 8, new ArrayListSerializer(StringSerializer.INSTANCE), self.imageUrls);
        output.ColorUtilsCompanion(serialDesc, 9, new ArrayListSerializer(STRProductVariant.a.a), self.variants);
        if (output.IsEnabledMessage(serialDesc) || self.ctaText != null) {
            output.ColorUtils(serialDesc, 10, StringSerializer.INSTANCE, self.ctaText);
        }
        if (output.IsEnabledMessage(serialDesc) || !Intrinsics.areEqual(self.wishlist, Boolean.FALSE)) {
            output.ColorUtils(serialDesc, 11, BooleanSerializer.INSTANCE, self.wishlist);
        }
        if (output.IsEnabledMessage(serialDesc) || self.accountId != null) {
            output.ColorUtils(serialDesc, 12, IntSerializer.INSTANCE, self.accountId);
        }
        if (output.IsEnabledMessage(serialDesc) || self.id != null) {
            output.ColorUtils(serialDesc, 13, StringSerializer.INSTANCE, self.id);
        }
        if (output.IsEnabledMessage(serialDesc) || self.availability != null) {
            output.ColorUtils(serialDesc, 14, StringSerializer.INSTANCE, self.availability);
        }
        if (output.IsEnabledMessage(serialDesc) || self.formattedPrice != null) {
            output.ColorUtils(serialDesc, 15, StringSerializer.INSTANCE, self.formattedPrice);
        }
        if (output.IsEnabledMessage(serialDesc) || self.formattedSalesPrice != null) {
            output.ColorUtils(serialDesc, 16, StringSerializer.INSTANCE, self.formattedSalesPrice);
        }
    }

    public final boolean hasSpecialPrice$storyly_release() {
        Float f;
        return ((Intrinsics.areEqual(this.salesPrice, this.price) || (f = this.salesPrice) == null || Intrinsics.areEqual(f, 0.0f)) && this.formattedSalesPrice == null) ? false : true;
    }

    public final boolean isAvailable$storyly_release() {
        return !Intrinsics.areEqual(this.availability, AdkSettings.PLATFORM_TYPE_MOBILE);
    }

    public final boolean isContentSame$storyly_release(STRProductItem item) {
        if (Intrinsics.areEqual(this.imageUrls, item == null ? null : item.imageUrls)) {
            if (Intrinsics.areEqual(this.title, item != null ? item.title : null) && this.price == item.price && Intrinsics.areEqual(this.salesPrice, item.salesPrice) && Intrinsics.areEqual(this.currency, item.currency) && Intrinsics.areEqual(this.variants, item.variants)) {
                return true;
            }
        }
        return false;
    }

    public final String provideFormattedPrice$storyly_release(STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        String str = this.formattedPrice;
        if (str != null) {
            return str;
        }
        f priceFormatter$storyly_release = sTRConfig.getProduct().getPriceFormatter$storyly_release();
        if (priceFormatter$storyly_release == null) {
            return null;
        }
        return priceFormatter$storyly_release.a(Float.valueOf(this.price), this.currency);
    }

    public final String provideFormattedSalesPrice$storyly_release(STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        String str = this.formattedSalesPrice;
        if (str != null) {
            return str;
        }
        f priceFormatter$storyly_release = sTRConfig.getProduct().getPriceFormatter$storyly_release();
        if (priceFormatter$storyly_release == null) {
            return null;
        }
        Float f = this.salesPrice;
        return priceFormatter$storyly_release.a(Float.valueOf(f == null ? this.price : f.floatValue()), this.currency);
    }

    public final void serialize$storyly_release(JsonObjectBuilder jsonBuilder, String language, String country, Integer num, Float totalPrice) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(jsonBuilder, "");
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "id", this.id);
        JsonElementBuildersKt.IsEnabledMessage(jsonBuilder, "account_id", this.accountId);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "p_id", this.productId);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "p_group_id", this.productGroupId);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "title", this.title);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "url", this.url);
        List<String> list = this.imageUrls;
        if (list == null) {
            listEmptyList = null;
        } else {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.ColorUtils((String) it.next()));
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        JsonArray jsonArray = new JsonArray(listEmptyList);
        Intrinsics.checkNotNullParameter("image_urls", "");
        Intrinsics.checkNotNullParameter(jsonArray, "");
        jsonBuilder.IsEnabledMessageCompanion.put("image_urls", jsonArray);
        JsonElementBuildersKt.IsEnabledMessage(jsonBuilder, FirebaseAnalytics.Param.PRICE, Float.valueOf(this.price));
        JsonElementBuildersKt.IsEnabledMessage(jsonBuilder, "sales_price", this.salesPrice);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, FirebaseAnalytics.Param.CURRENCY, this.currency);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "language", language);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "country", country);
        JsonElementBuildersKt.IsEnabledMessage(jsonBuilder, FirebaseAnalytics.Param.QUANTITY, num);
        JsonElementBuildersKt.IsEnabledMessage(jsonBuilder, "total_price", totalPrice);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonBuilder, "availability", this.availability);
    }

    public STRProductItem(String str, String str2, String str3, String str4, String str5, float f, Float f2, String str6, List<String> list, List<STRProductVariant> list2, String str7, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.productId = str;
        this.productGroupId = str2;
        this.title = str3;
        this.url = str4;
        this.desc = str5;
        this.price = f;
        this.salesPrice = f2;
        this.currency = str6;
        this.imageUrls = list;
        this.variants = list2;
        this.ctaText = str7;
        this.wishlist = bool;
    }

    public /* synthetic */ STRProductItem(String str, String str2, String str3, String str4, String str5, float f, Float f2, String str6, List list, List list2, String str7, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, f, (i & 64) != 0 ? null : f2, str6, list, list2, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? Boolean.FALSE : bool);
    }

    public final STRProductItem clone$storyly_release() {
        String str = this.productId;
        String str2 = this.productGroupId;
        String str3 = this.title;
        String str4 = this.url;
        String str5 = this.desc;
        float f = this.price;
        Float f2 = this.salesPrice;
        String str6 = this.currency;
        List<String> list = this.imageUrls;
        List<STRProductVariant> list2 = this.variants;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((STRProductVariant) it.next()).copy$storyly_release());
        }
        STRProductItem sTRProductItem = new STRProductItem(str, str2, str3, str4, str5, f, f2, str6, list, arrayList, this.ctaText, null, 2048, null);
        sTRProductItem.setAccountId$storyly_release(getAccountId());
        sTRProductItem.setAvailability$storyly_release(getAvailability());
        sTRProductItem.setFormattedPrice$storyly_release(getFormattedPrice());
        sTRProductItem.setFormattedSalesPrice$storyly_release(getFormattedSalesPrice());
        sTRProductItem.setId$storyly_release(getId());
        return sTRProductItem;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRProductItem(productId=");
        sb.append(this.productId);
        sb.append(", productGroupId=");
        sb.append(this.productGroupId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", desc=");
        sb.append((Object) this.desc);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", salesPrice=");
        sb.append(this.salesPrice);
        sb.append(", currency=");
        sb.append(this.currency);
        sb.append(", imageUrls=");
        sb.append(this.imageUrls);
        sb.append(", variants=");
        sb.append(this.variants);
        sb.append(", ctaText=");
        sb.append((Object) this.ctaText);
        sb.append(", wishlist=");
        sb.append(this.wishlist);
        sb.append(')');
        return sb.toString();
    }

    public final void setWishlist(Boolean bool) {
        this.wishlist = bool;
    }

    public final void setVariants(List<STRProductVariant> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.variants = list;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.url = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
    }

    public final void setSalesPrice(Float f) {
        this.salesPrice = f;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.productId = str;
    }

    public final void setProductGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.productGroupId = str;
    }

    public final void setPrice(float f) {
        this.price = f;
    }

    public final void setImageUrls(List<String> list) {
        this.imageUrls = list;
    }

    public final void setId$storyly_release(String str) {
        this.id = str;
    }

    public final void setFormattedSalesPrice$storyly_release(String str) {
        this.formattedSalesPrice = str;
    }

    public final void setFormattedPrice$storyly_release(String str) {
        this.formattedPrice = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setCurrency(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.currency = str;
    }

    public final void setCtaText(String str) {
        this.ctaText = str;
    }

    public final void setAvailability$storyly_release(String str) {
        this.availability = str;
    }

    public final void setAccountId$storyly_release(Integer num) {
        this.accountId = num;
    }

    public final int hashCode() {
        int iHashCode = this.productId.hashCode();
        int iHashCode2 = this.productGroupId.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.url.hashCode();
        String str = this.desc;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.price);
        Float f = this.salesPrice;
        int iHashCode6 = f == null ? 0 : f.hashCode();
        int iHashCode7 = this.currency.hashCode();
        List<String> list = this.imageUrls;
        int iHashCode8 = list == null ? 0 : list.hashCode();
        int iHashCode9 = this.variants.hashCode();
        String str2 = this.ctaText;
        int iHashCode10 = str2 == null ? 0 : str2.hashCode();
        Boolean bool = this.wishlist;
        return (((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iFloatToIntBits) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean getWishlist() {
        return this.wishlist;
    }

    public final List<STRProductVariant> getVariants() {
        return this.variants;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Float getSalesPrice() {
        return this.salesPrice;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductGroupId() {
        return this.productGroupId;
    }

    public final float getPrice() {
        return this.price;
    }

    public final List<String> getImageUrls() {
        return this.imageUrls;
    }

    /* JADX INFO: renamed from: getId$storyly_release, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: getFormattedSalesPrice$storyly_release, reason: from getter */
    public final String getFormattedSalesPrice() {
        return this.formattedSalesPrice;
    }

    /* JADX INFO: renamed from: getFormattedPrice$storyly_release, reason: from getter */
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: getAvailability$storyly_release, reason: from getter */
    public final String getAvailability() {
        return this.availability;
    }

    /* JADX INFO: renamed from: getAccountId$storyly_release, reason: from getter */
    public final Integer getAccountId() {
        return this.accountId;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof STRProductItem)) {
            return false;
        }
        STRProductItem sTRProductItem = (STRProductItem) other;
        return Intrinsics.areEqual(this.productId, sTRProductItem.productId) && Intrinsics.areEqual(this.productGroupId, sTRProductItem.productGroupId) && Intrinsics.areEqual(this.title, sTRProductItem.title) && Intrinsics.areEqual(this.url, sTRProductItem.url) && Intrinsics.areEqual(this.desc, sTRProductItem.desc) && Intrinsics.areEqual((Object) Float.valueOf(this.price), (Object) Float.valueOf(sTRProductItem.price)) && Intrinsics.areEqual((Object) this.salesPrice, (Object) sTRProductItem.salesPrice) && Intrinsics.areEqual(this.currency, sTRProductItem.currency) && Intrinsics.areEqual(this.imageUrls, sTRProductItem.imageUrls) && Intrinsics.areEqual(this.variants, sTRProductItem.variants) && Intrinsics.areEqual(this.ctaText, sTRProductItem.ctaText) && Intrinsics.areEqual(this.wishlist, sTRProductItem.wishlist);
    }

    public final STRProductItem copy(String productId, String productGroupId, String title, String url, String desc, float f, Float salesPrice, String str, List<String> imageUrls, List<STRProductVariant> variants, String ctaText, Boolean wishlist) {
        Intrinsics.checkNotNullParameter(productId, "");
        Intrinsics.checkNotNullParameter(productGroupId, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(variants, "");
        return new STRProductItem(productId, productGroupId, title, url, desc, f, salesPrice, str, imageUrls, variants, ctaText, wishlist);
    }

    public final List<String> component9() {
        return this.imageUrls;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getSalesPrice() {
        return this.salesPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductGroupId() {
        return this.productGroupId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getWishlist() {
        return this.wishlist;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    public final List<STRProductVariant> component10() {
        return this.variants;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<STRProductItem> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.managers.product.STRProductItem", aVar, 17);
            pluginGeneratedSerialDescriptor.ColorUtils("productId", false);
            pluginGeneratedSerialDescriptor.ColorUtils("productGroupId", false);
            pluginGeneratedSerialDescriptor.ColorUtils("title", false);
            pluginGeneratedSerialDescriptor.ColorUtils("url", false);
            pluginGeneratedSerialDescriptor.ColorUtils("desc", false);
            pluginGeneratedSerialDescriptor.ColorUtils(FirebaseAnalytics.Param.PRICE, false);
            pluginGeneratedSerialDescriptor.ColorUtils("salesPrice", true);
            pluginGeneratedSerialDescriptor.ColorUtils(FirebaseAnalytics.Param.CURRENCY, false);
            pluginGeneratedSerialDescriptor.ColorUtils("imageUrls", false);
            pluginGeneratedSerialDescriptor.ColorUtils("variants", false);
            pluginGeneratedSerialDescriptor.ColorUtils("ctaText", true);
            pluginGeneratedSerialDescriptor.ColorUtils("wishlist", true);
            pluginGeneratedSerialDescriptor.ColorUtils("accountId", true);
            pluginGeneratedSerialDescriptor.ColorUtils("id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("availability", true);
            pluginGeneratedSerialDescriptor.ColorUtils("formattedPrice", true);
            pluginGeneratedSerialDescriptor.ColorUtils("formattedSalesPrice", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.FlutterError(stringSerializer), floatSerializer, BuiltinSerializersKt.FlutterError(floatSerializer), StringSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(new ArrayListSerializer(StringSerializer.INSTANCE)), new ArrayListSerializer(STRProductVariant.a.a), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(BooleanSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objIsEnabledMessage;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            float fColorUtils;
            String str;
            Object obj;
            Object objColorUtilsCompanion3;
            int i;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            String str2;
            String str3;
            Object obj2;
            Object obj3;
            String str4;
            Object objColorUtilsCompanion6;
            String str5;
            Object obj4;
            Object obj5;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            String strToggleMessageCompanion = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                String strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                String strToggleMessageCompanion5 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 3);
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, null);
                float fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 5);
                Object objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, FloatSerializer.INSTANCE, null);
                String strToggleMessageCompanion6 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 7);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                Object objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 9, new ArrayListSerializer(STRProductVariant.a.a), null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, BooleanSerializer.INSTANCE, null);
                Object objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, StringSerializer.INSTANCE, null);
                i = 131071;
                str5 = strToggleMessageCompanion6;
                fColorUtils = fColorUtils2;
                obj2 = objColorUtilsCompanion7;
                obj4 = objColorUtilsCompanion9;
                str4 = strToggleMessageCompanion3;
                objColorUtilsCompanion2 = objColorUtilsCompanion11;
                objColorUtilsCompanion = objColorUtilsCompanion12;
                str2 = strToggleMessageCompanion4;
                str = strToggleMessageCompanion5;
                objIsEnabledMessage = objIsEnabledMessage2;
                obj = objColorUtilsCompanion8;
                obj3 = objColorUtilsCompanion10;
                str3 = strToggleMessageCompanion2;
            } else {
                int i2 = 16;
                int i3 = 0;
                boolean z = true;
                Object objColorUtilsCompanion13 = null;
                Object objColorUtilsCompanion14 = null;
                objIsEnabledMessage = null;
                Object objColorUtilsCompanion15 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion16 = null;
                Object objColorUtilsCompanion17 = null;
                objColorUtilsCompanion2 = null;
                Object objColorUtilsCompanion18 = null;
                String strToggleMessageCompanion7 = null;
                String strToggleMessageCompanion8 = null;
                String strToggleMessageCompanion9 = null;
                Object objColorUtilsCompanion19 = null;
                Object objColorUtilsCompanion20 = null;
                fColorUtils = 0.0f;
                String strToggleMessageCompanion10 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z = false;
                            objColorUtilsCompanion14 = objColorUtilsCompanion14;
                            break;
                        case 0:
                            obj5 = objColorUtilsCompanion14;
                            strToggleMessageCompanion9 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i3 |= 1;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 1:
                            obj5 = objColorUtilsCompanion14;
                            i3 |= 2;
                            strToggleMessageCompanion10 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 2:
                            obj5 = objColorUtilsCompanion14;
                            strToggleMessageCompanion8 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                            i3 |= 4;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 3:
                            obj5 = objColorUtilsCompanion14;
                            strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 3);
                            i3 |= 8;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 4:
                            obj5 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, objColorUtilsCompanion13);
                            i3 |= 16;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 5:
                            obj5 = objColorUtilsCompanion14;
                            fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 5);
                            i3 |= 32;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 6:
                            obj5 = objColorUtilsCompanion14;
                            objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, FloatSerializer.INSTANCE, objColorUtilsCompanion19);
                            i3 |= 64;
                            objColorUtilsCompanion20 = objColorUtilsCompanion20;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 7:
                            obj5 = objColorUtilsCompanion14;
                            strToggleMessageCompanion7 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 7);
                            i3 |= 128;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 8:
                            obj5 = objColorUtilsCompanion14;
                            objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, new ArrayListSerializer(StringSerializer.INSTANCE), objColorUtilsCompanion20);
                            i3 |= 256;
                            objColorUtilsCompanion14 = obj5;
                            i2 = 16;
                            break;
                        case 9:
                            objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 9, new ArrayListSerializer(STRProductVariant.a.a), objIsEnabledMessage);
                            i3 |= 512;
                            i2 = 16;
                            break;
                        case 10:
                            objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, StringSerializer.INSTANCE, objColorUtilsCompanion18);
                            i3 |= 1024;
                            i2 = 16;
                            break;
                        case 11:
                            objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, BooleanSerializer.INSTANCE, objColorUtilsCompanion16);
                            i3 |= 2048;
                            i2 = 16;
                            break;
                        case 12:
                            objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, IntSerializer.INSTANCE, objColorUtilsCompanion14);
                            i3 |= 4096;
                            i2 = 16;
                            break;
                        case 13:
                            objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, StringSerializer.INSTANCE, objColorUtilsCompanion17);
                            i3 |= 8192;
                            i2 = 16;
                            break;
                        case 14:
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, StringSerializer.INSTANCE, objColorUtilsCompanion2);
                            i3 |= 16384;
                            i2 = 16;
                            break;
                        case 15:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, StringSerializer.INSTANCE, objColorUtilsCompanion);
                            i3 |= 32768;
                            i2 = 16;
                            break;
                        case 16:
                            objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i2, StringSerializer.INSTANCE, objColorUtilsCompanion15);
                            i3 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                Object obj6 = objColorUtilsCompanion14;
                str = strToggleMessageCompanion;
                obj = objColorUtilsCompanion19;
                objColorUtilsCompanion3 = objColorUtilsCompanion15;
                i = i3;
                objColorUtilsCompanion4 = objColorUtilsCompanion17;
                objColorUtilsCompanion5 = objColorUtilsCompanion18;
                str2 = strToggleMessageCompanion8;
                str3 = strToggleMessageCompanion9;
                obj2 = objColorUtilsCompanion13;
                obj3 = obj6;
                Object obj7 = objColorUtilsCompanion16;
                str4 = strToggleMessageCompanion10;
                objColorUtilsCompanion6 = objColorUtilsCompanion20;
                str5 = strToggleMessageCompanion7;
                obj4 = obj7;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new STRProductItem(i, str3, str4, str2, str, (String) obj2, fColorUtils, (Float) obj, str5, (List) objColorUtilsCompanion6, (List) objIsEnabledMessage, (String) objColorUtilsCompanion5, (Boolean) obj4, (Integer) obj3, (String) objColorUtilsCompanion4, (String) objColorUtilsCompanion2, (String) objColorUtilsCompanion, (String) objColorUtilsCompanion3, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            STRProductItem sTRProductItem = (STRProductItem) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(sTRProductItem, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            STRProductItem.write$Self(sTRProductItem, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtilsCompanion() {
            return b;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }
}
