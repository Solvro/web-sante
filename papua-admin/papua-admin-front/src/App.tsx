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

interface Props {

}

export interface LoggedInProps {
    setLoggedIn: (flag: boolean) => void
}

class App extends Component<Props, AppState> {

    constructor(props: Props) {
        super(props);
        console.log(sessionStorage.getItem(JWT_TOKEN) != null);
        if(sessionStorage.getItem(JWT_TOKEN) != null)
            this.state = {loggedIn: true};
        else
            this.state = {loggedIn: false};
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
                    <Route path={'/signup'} component={SignUp}/>
                    <Route path={'/upload'} component={Upload}/>
                </Switch>
            </BrowserRouter>
        );
    }
}

export default App;

export interface Authorization {
  accessToken: string;
  username: string;
}
