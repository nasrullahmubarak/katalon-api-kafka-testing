ResponseObject response = WS.sendRequest(findTestObject('API_Endpoints/GET_FetchData'))
WS.verifyResponseStatusCode(response, 200)
WS.verifyElementPropertyValue(response, 'id', 1)
