package com.zebrunner.carina;

import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.demo.api.*;
import org.testng.annotations.Test;

public class ToDoApiTest implements IAbstractTest {

    @Test
    public void testGetToDo() {

        GetToDoMethod getToDoMethod = new GetToDoMethod("3");
        getToDoMethod.setResponseTemplate("api/todos/_get/rs.json");
        getToDoMethod.callAPI();
        getToDoMethod.validateResponse();
    }

    @Test
    public void testPostToDo() {
        PostToDoMethod postToDoMethod = new PostToDoMethod();

        postToDoMethod.addProperty("user_id", 99);
        postToDoMethod.addProperty("todo_title", "VVolkava test 1");
        postToDoMethod.addProperty("is_completed", true);

        postToDoMethod.callAPI();
        postToDoMethod.validateResponse();
    }

    @Test
    public void testPostToDoMissingTitle() {
        PostToDoMissingTitleMethod postMethod = new PostToDoMissingTitleMethod();
        postMethod.callAPI();
    }

    @Test
    public void testPutToDo() {
        PutToDoMethod putToDoMethod = new PutToDoMethod(1);
        putToDoMethod.callAPI();
        putToDoMethod.validateResponse();
    }

    @Test
    public void testDeleteToDo() {
        DeleteToDoMethod deleteToDoMethod = new DeleteToDoMethod(1);
        deleteToDoMethod.setId(1);
        deleteToDoMethod.callAPI();
    }


}