package com.api.utils;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class ReportFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec, FilterContext ctx) {
        Response response = ctx.next(requestSpec, responseSpec);

        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().info("<b>Request URL:</b> " + requestSpec.getURI());
            ExtentReportManager.getTest().info("<b>Request Method:</b> " + requestSpec.getMethod());
            
            if (requestSpec.getBody() != null) {
                ExtentReportManager.getTest().info("<b>Request Body:</b> <pre>" + requestSpec.getBody().toString() + "</pre>");
            }

            ExtentReportManager.getTest().info("<b>Response Status:</b> " + response.getStatusCode());
            ExtentReportManager.getTest().info("<b>Response Body:</b> <pre>" + response.asPrettyString() + "</pre>");
        }

        return response;
    }
}
