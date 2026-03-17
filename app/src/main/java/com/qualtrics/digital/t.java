package com.qualtrics.digital;

import com.google.gson.JsonObject;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
interface t {
    @FormUrlEncoded
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/")
    Call<Void> a(@Query(ColorUtils = "Q_PageView") int i, @Query(ColorUtils = "Q_ZID") String str, @Query(ColorUtils = "Q_LOC") String str2, @Query(ColorUtils = "r") String str3, @Query(ColorUtils = "Q_CLIENTTYPE") String str4, @Query(ColorUtils = "Q_CLIENTVERSION") String str5, @Query(ColorUtils = "Q_DEVICEOS") String str6, @Query(ColorUtils = "Q_DEVICETYPE") String str7, @Field(IsEnabledMessageCompanion = "BrandID") String str8, @Field(IsEnabledMessageCompanion = "ZoneID") String str9);

    @FormUrlEncoded
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/")
    Call<Void> a(@Query(ColorUtils = "Q_PageView") int i, @Query(ColorUtils = "Q_SIID") String str, @Query(ColorUtils = "Q_CID") String str2, @Query(ColorUtils = "Q_ASID") String str3, @Query(ColorUtils = "Q_LOC") String str4, @Query(ColorUtils = "r") String str5, @Query(ColorUtils = "Q_CLIENTTYPE") String str6, @Query(ColorUtils = "Q_CLIENTVERSION") String str7, @Query(ColorUtils = "Q_DEVICEOS") String str8, @Query(ColorUtils = "Q_DEVICETYPE") String str9, @Field(IsEnabledMessageCompanion = "BrandID") String str10, @Field(IsEnabledMessageCompanion = "ZoneID") String str11);

    @FormUrlEncoded
    @Headers(FlutterError = {"Content-Type: application/x-www-form-urlencoded"})
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/")
    Call<Void> a(@Query(ColorUtils = "Q_Impress") int i, @Query(ColorUtils = "Q_SIID") String str, @Query(ColorUtils = "Q_CID") String str2, @Query(ColorUtils = "Q_ASID") String str3, @Query(ColorUtils = "Q_LOC") String str4, @Query(ColorUtils = "r") String str5, @Query(ColorUtils = "Q_CLIENTTYPE") String str6, @Query(ColorUtils = "Q_CLIENTVERSION") String str7, @Query(ColorUtils = "Q_DEVICEOS") String str8, @Query(ColorUtils = "Q_DEVICETYPE") String str9, @Field(IsEnabledMessageCompanion = "BrandDC") String str10, @Field(IsEnabledMessageCompanion = "ExtRef") String str11, @Field(IsEnabledMessageCompanion = "DistributionID") String str12, @Field(IsEnabledMessageCompanion = "ContactID") String str13, @Field(IsEnabledMessageCompanion = "DirectoryID") String str14, @Field(IsEnabledMessageCompanion = "SurveyID") String str15, @Field(IsEnabledMessageCompanion = "ZoneID") String str16, @Field(IsEnabledMessageCompanion = "BrandID") String str17);

    @GET(ColorUtilsCompanion = "WRSiteInterceptEngine/Asset.php")
    Call<JsonObject> a(@Query(ColorUtils = "Module") String str, @Query(ColorUtils = "Version") int i, @Query(ColorUtils = "Q_InterceptID") String str2, @Query(ColorUtils = "Q_CLIENTTYPE") String str3, @Query(ColorUtils = "Q_CLIENTVERSION") String str4, @Query(ColorUtils = "Q_DEVICEOS") String str5, @Query(ColorUtils = "Q_DEVICETYPE") String str6);

    @GET(ColorUtilsCompanion = "WRSiteInterceptEngine/Asset.php")
    Call<Intercept> a(@Query(ColorUtils = "Module") String str, @Query(ColorUtils = "Version") int i, @Query(ColorUtils = "Q_FULL_DEFINITION") boolean z, @Query(ColorUtils = "Q_CLIENTTYPE") String str2, @Query(ColorUtils = "Q_CLIENTVERSION") String str3, @Query(ColorUtils = "Q_DEVICEOS") String str4, @Query(ColorUtils = "Q_DEVICETYPE") String str5);

    @Headers(FlutterError = {"Content-Type: application/json"})
    @POST
    Call<ResponseBody> a(@Url String str, @Body JsonObject jsonObject);

    @FormUrlEncoded
    @Headers(FlutterError = {"Content-Type: application/x-www-form-urlencoded"})
    @POST
    Call<ResponseBody> a(@Url String str, @Query(ColorUtils = "SurveyId") String str2, @Query(ColorUtils = "InterceptId") String str3, @Field(IsEnabledMessageCompanion = "Q_PostResponse") String str4, @Field(IsEnabledMessageCompanion = "ED") String str5);

    @FormUrlEncoded
    @Headers(FlutterError = {"Content-Type: application/x-www-form-urlencoded"})
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/Ajax.php")
    Call<Void> a(@Field(IsEnabledMessageCompanion = "LevelName") String str, @Field(IsEnabledMessageCompanion = "Message") String str2, @Query(ColorUtils = "action") String str3, @Query(ColorUtils = "Q_CLIENTTYPE") String str4, @Query(ColorUtils = "Q_CLIENTVERSION") String str5, @Query(ColorUtils = "Q_DEVICEOS") String str6, @Query(ColorUtils = "Q_DEVICETYPE") String str7);

    @FormUrlEncoded
    @Headers(FlutterError = {"Content-Type: application/x-www-form-urlencoded"})
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/")
    Call<Void> b(@Query(ColorUtils = "Q_Click") int i, @Query(ColorUtils = "Q_SIID") String str, @Query(ColorUtils = "Q_CID") String str2, @Query(ColorUtils = "Q_ASID") String str3, @Query(ColorUtils = "Q_LOC") String str4, @Query(ColorUtils = "r") String str5, @Query(ColorUtils = "Q_CLIENTTYPE") String str6, @Query(ColorUtils = "Q_CLIENTVERSION") String str7, @Query(ColorUtils = "Q_DEVICEOS") String str8, @Query(ColorUtils = "Q_DEVICETYPE") String str9, @Field(IsEnabledMessageCompanion = "ZoneID") String str10, @Field(IsEnabledMessageCompanion = "BrandID") String str11);

    @POST
    Call<JsonObject> b(@Url String str, @Body JsonObject jsonObject);

    @GET(ColorUtilsCompanion = "WRSiteInterceptEngine/AssetVersions.php")
    Call<ProjectAssetVersions> b(@Query(ColorUtils = "Q_InterceptID") String str, @Query(ColorUtils = "Q_CLIENTTYPE") String str2, @Query(ColorUtils = "Q_CLIENTVERSION") String str3, @Query(ColorUtils = "Q_DEVICEOS") String str4, @Query(ColorUtils = "Q_DEVICETYPE") String str5);

    @FormUrlEncoded
    @Headers(FlutterError = {"Content-Type: application/x-www-form-urlencoded"})
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/MobileTargeting")
    Call<TargetingResponse> b(@Query(ColorUtils = "Q_ZoneID") String str, @Field(IsEnabledMessageCompanion = "extRef") String str2, @Query(ColorUtils = "extRef") String str3, @Query(ColorUtils = "Q_CLIENTTYPE") String str4, @Query(ColorUtils = "Q_CLIENTVERSION") String str5, @Query(ColorUtils = "Q_DEVICEOS") String str6, @Query(ColorUtils = "Q_DEVICETYPE") String str7);

    @FormUrlEncoded
    @Headers(FlutterError = {"Content-Type: application/x-www-form-urlencoded"})
    @POST(ColorUtilsCompanion = "WRSiteInterceptEngine/MobileXmdDcfEval")
    Call<ContactFrequencyResponse> c(@Query(ColorUtils = "Q_ZoneID") String str, @Field(IsEnabledMessageCompanion = "extRef") String str2, @Field(IsEnabledMessageCompanion = "ContactFrequencyDebugIntercepts") String str3, @Query(ColorUtils = "Q_CLIENTTYPE") String str4, @Query(ColorUtils = "Q_CLIENTVERSION") String str5, @Query(ColorUtils = "Q_DEVICEOS") String str6, @Query(ColorUtils = "Q_DEVICETYPE") String str7);
}
