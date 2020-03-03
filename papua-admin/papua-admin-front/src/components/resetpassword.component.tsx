import React, {ChangeEvent, Component, FormEvent} from 'react';
import {LoggedInProps} from "../App";
import Error from "./error.component";
import {changePassword} from "../api/accountActions";
import {AxiosError} from "axios";
import Success from "./success.component";
import isSignedIn from "../utils/isSignedIn";
import {UNAUTHORIZED_STATUS_CODE} from "../types/constants";

export interface PasswordState {
    newPassword: string,
    errorMessage?: string,
    successMessage?: string
}


export default class ResetPassword extends Component<LoggedInProps, PasswordState> {

    state: PasswordState = {
        newPassword: "",
        errorMessage: undefined,
        successMessage: undefined
    };

    onChange = (event: ChangeEvent<HTMLInputElement>) => {
        this.setState({
            newPassword: event.target.value
        });
    };

    onSubmit = (event: FormEvent<HTMLFormElement>) => {
        event.preventDefault();
        changePassword({data: this.state.newPassword})
            .then(() => this.setState({
                successMessage: "Password changed!",
                errorMessage: undefined
            }))
            .catch((reason: AxiosError) => {
                if (reason.response!.status === UNAUTHORIZED_STATUS_CODE) {
                    sessionStorage.clear();
                    this.props.setLoggedIn(false);
                }
                this.setState({
                    errorMessage: reason.response!.data.message,
                    successMessage: undefined
                })
            });
    };

    render() {
        if (isSignedIn()) {
            return (
                <div className="container">
                    <div className="row">
                        <h4 className="center">Change password</h4>
                        <form className="col s6 offset-s3" onSubmit={this.onSubmit}>
                            <div className="row">
                                <div className="input-field col s12">
                                    <label htmlFor="new_password">New password</label>
                                    <input id="new_password" type="password" className="validate" required
                                           onChange={this.onChange}/>
                                </div>
                            </div>
                            <button className="btn waves-effect waves-light" type="submit" name="action">Change</button>
                        </form>
                    </div>
                    <div className="row">
                        {this.state.errorMessage && <Error message={this.state.errorMessage}/>}
                        {this.state.successMessage && <Success message={this.state.successMessage}/>}
                    </div>
                </div>
            )
        } else {
            return (
                <div className="container">
                    <Error message={'401 Unauthorized'}/>
                </div>
            )
        }
    }
}
