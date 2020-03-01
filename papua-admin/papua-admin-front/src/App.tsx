import React from 'react';
import SignIn from "./components/signin.component";
import {BrowserRouter, Route, Switch} from "react-router-dom";
import Home from "./components/home.component";
import setAuthorizationToken from "./utils/setAuthorizationToken";
import Navbar from "./components/Navbar";

const App = () => {
    setAuthorizationToken();
    return (
    <BrowserRouter>
        <Navbar />
        <Switch>
            <Route exact path={'/'} component={Home}/>
            <Route path={'/signin'} component={SignIn}/>
            {/*<Route path={'/signup'} component={SignIn}/>*/}
            {/*<Route path={'/me'} component={SignIn}/>*/}
            {/*<Route path={'/upload'} component={SignIn}/>*/}
        </Switch>
    </BrowserRouter>
  );
};

export default App;

export interface Authorization {
  accessToken: string;
  username: string;
}
