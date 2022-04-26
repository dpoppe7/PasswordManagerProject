package com.example.passwordmanagerproject


import android.content.Context
import android.net.Uri
import android.util.Log
import com.android.volley.Request
import com.android.volley.VolleyError
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException
import org.json.JSONObject


//const val WEBAPI_BASE_URL = "https://api.pwnedpasswords.com/range/"
const val API_KEY = "7a1756d3fa99428889c6fce797baedda"


class HIBP (context: Context){


    interface OnSuffixReceivedListener {
        fun onSuffixReceived(suffixList: JSONObject)
        fun onErrorResponse(error: VolleyError)

    }

    private val hashUtils = HashUtils
    private lateinit var hashedPassword: String

    private var requestQueue = Volley.newRequestQueue(context)

    fun testPassword(password: String): Boolean{

        hashedPassword= hashUtils.sha1(password)
        var prefix = hashedPassword.subSequence(0,4)
        var suffix = hashedPassword.subSequence(5, 34)
        //send prefix to api

        //api returns a list of suffixes

        // for i in list of suffixes, test suffix.


        //return if true or not

      return  true
    }
    fun fetchQuestions(prefix: String, listener: OnSuffixReceivedListener) {
        val url = Uri.parse(WEBAPI_BASE_URL).buildUpon()
            .appendPath(prefix)
            .build().toString()

        // Request questions for this subject
        val jsObjRequest = JsonObjectRequest(
            Request.Method.GET, url, null,
            { response -> listener.onSuffixReceived(response)},
            { error -> listener.onErrorResponse(error) })

        requestQueue.add(jsObjRequest)
    }



}