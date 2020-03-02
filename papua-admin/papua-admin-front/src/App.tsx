import React from 'react';
import SignIn from "./components/signin.component";
import {BrowserRouter, Route, Switch} from "react-router-dom";
import Home from "./components/home.component";
import setAuthorizationToken from "./utils/setAuthorizationToken";
import NavbarComponent from "./components/navbar.component";
import SignUp from "./components/signup.component";
import Upload from "./components/upload.component";

const App = () => {
    setAuthorizationToken();
    return (
    <BrowserRouter>
        <NavbarComponent />
        <Switch>
            <Route exact path={'/'} component={Home}/>
            <Route path={'/signin'} component={SignIn}/>
            <Route path={'/signup'} component={SignUp}/>
            {/*<Route path={'/me'} component={SignIn}/>*/}
            <Route path={'/upload'} component={Upload}/>
        </Switch>
    </BrowserRouter>
  );
};

export default App;

export interface Authorization {
  accessToken: string;
  username: string;
}
