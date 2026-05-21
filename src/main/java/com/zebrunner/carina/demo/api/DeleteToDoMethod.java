package com.zebrunner.carina.demo.api;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.utils.config.Configuration;

@Endpoint(url = "${base_url}/todos/${id}", methodType = HttpMethodType.DELETE)
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class DeleteToDoMethod extends AbstractApiMethodV2 {

    public DeleteToDoMethod(int id) {
        replaceUrlPlaceholder("base_url", Configuration.getRequired("api_url"));
            }

    public void setId(int id) {
        replaceUrlPlaceholder("id", String.valueOf(id));
    }
}