import React, {ChangeEvent, Component, FormEvent} from "react";
import {login} from '../api/authActions';
import setAuthorizationToken from "../utils/setAuthorizationToken";
import {AxiosError, AxiosResponse} from "axios";
import Error from "./error.component";
import {LoggedInProps} from "../App";
import {ErrorMessage} from "../types/interfaces";
import setStorageSessionData from "../utils/setStorageSessionData";

export interface LoginState extends ErrorMessage {
    username?: string,
    password?: string
}

export default class SignIn extends Component<LoggedInProps, LoginState> {

    state: LoginState = {
        username: "",
        password: "",
        errorMessage: undefined
    };

    onSubmit = (event: FormEvent<HTMLFormElement>) => {
        event.preventDefault();
        const {username, password} = this.state;
        login({username, password})
            .then((res: AxiosResponse) => {
                setStorageSessionData(res);
                this.props.setLoggedIn(true);
                setAuthorizationToken();
            })
            .catch((reason: AxiosError) => {
                this.setState({
                    errorMessage: reason.response!.data.message
                })
            });
    };

    onChange = (event: ChangeEvent<HTMLInputElement>): void => {
        this.setState({
            [event.target.id]: event.target.value
        });
    };

    render() {
        return (
            <div className="container">
                <div className="row">
                    <h4 className="center">Sign in!</h4>
                    <form className="col s6 offset-s3" onSubmit={this.onSubmit}>
                        <div className="row">
                            <div className="input-field col s12">
                                <label htmlFor="username">Login</label>
                                <input id="username" type="text" className="validate" required
                                       onChange={this.onChange}/>
                            </div>
                        </div>
                        <div className="row">
                            <div className="input-field col s12">
                                <label htmlFor="password">Password</label>
                                <input id="password" type="password" className="validate" required
                                       onChange={this.onChange}/>
                            </div>
                        </div>
                        <button className="btn waves-effect waves-light" type="submit" name="action">Sign in!</button>
                    </form>
                </div>
                <div className="row">
                    {this.state.errorMessage && <Error message={this.state.errorMessage}/>}
                </div>
            </div>

        );
    }
};

