import React, {Component} from 'react';
import SignIn from "./components/signin.component";
import {BrowserRouter, Route, Switch} from "react-router-dom";
import setAuthorizationToken from "./utils/setAuthorizationToken";
import SignUp from "./components/signup.component";
import Upload from "./components/upload.component";
import Me from "./components/me.component";
import Navbar from "./components/navbar.component";
import {JWT_TOKEN} from "./types/constants";
import ResetPassword from "./components/resetpassword.component";
import GeneratePassword from "./components/generatepassword.component";

interface AppState {
    loggedIn?: boolean
}

export interface LoggedInProps {
    setLoggedIn: (flag: boolean) => void
}

class App extends Component<{}, AppState> {

    constructor(props: {}) {
        super(props);
        this.state = {loggedIn: sessionStorage.getItem(JWT_TOKEN) != null};
    }

    setLoggedIn = (flag: boolean) => {
        this.setState( {loggedIn: flag});
    };

    render() {
        setAuthorizationToken();
        return (
            <BrowserRouter>
                <Navbar loggedIn={this.state.loggedIn} setLoggedIn={this.setLoggedIn}/>
                <Switch>
                    <Route exact path={'/'}> {!this.state.loggedIn ? <SignIn  setLoggedIn={this.setLoggedIn} /> : <Me setLoggedIn={this.setLoggedIn}/>}</Route>
                    <Route path={'/reset'}><ResetPassword setLoggedIn={this.setLoggedIn} /></Route>
                    <Route path={'/generate'}><GeneratePassword setLoggedIn={this.setLoggedIn} /></Route>
                    <Route path={'/signup'}><SignUp setLoggedIn={this.setLoggedIn} /></Route>
                    <Route path={'/upload'}><Upload setLoggedIn={this.setLoggedIn} /></Route>
                </Switch>
            </BrowserRouter>
        );
    }
}

export default App;


