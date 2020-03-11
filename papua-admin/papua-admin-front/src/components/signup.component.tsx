import React, {ChangeEvent, Component, FormEvent} from "react";
import {signUp} from "../api/adminActions";
import Error from "./error.component";
import {AxiosError, AxiosResponse} from "axios";
import Success from "./success.component";
import isSignedIn from "../utils/isSignedIn";
import {LoggedInProps} from "../App";
import {ErrorMessage, SuccessMessage} from "../types/interfaces";
import checkIfIsUnauthorized from "../utils/checkIfIsUnauthorized";

export interface RegistrationState extends ErrorMessage, SuccessMessage {
    username?: string,
    firstName?: string,
    lastName?: string,
}

export default class SignUp extends Component<LoggedInProps, RegistrationState> {

    state: RegistrationState = {
        errorMessage: undefined,
        successMessage: undefined,
        username: "",
        firstName: "",
        lastName: "",
    };

    onSubmit = (event: FormEvent<HTMLFormElement>) => {
        event.preventDefault();

        const {username, firstName, lastName} = this.state;

        signUp({username, firstName, lastName})
            .then((newPasswordResponse: AxiosResponse) => {
                // @ts-ignore
                document.getElementById("sign-up-form")!.reset();
                this.setState({
                    successMessage: newPasswordResponse.data.data,
                    errorMessage: undefined
                })
            })
            .catch((reason: AxiosError) => {
                checkIfIsUnauthorized(reason, this.props);
                this.setState({
                    successMessage: undefined,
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
        if (isSignedIn()) {
            return (
                <div className="container">
                    <div className="row">
                        <h4 className="center">Register new user</h4>
                        <form className="col s6 offset-s3" id="sign-up-form" onSubmit={this.onSubmit}>
                            <div className="row">
                                <div className="input-field col s12">
                                    <label htmlFor="username">Login</label>
                                    <input id="username" type="text" className="validate" required
                                           onChange={this.onChange}/>
                                </div>
                            </div>
                            <div className="row">
                                <div className="input-field col s12">
                                    <label htmlFor="firstName">First Name</label>
                                    <input id="firstName" type="text" className="validate" required
                                           onChange={this.onChange}/>
                                </div>
                            </div>
                            <div className="row">
                                <div className="input-field col s12">
                                    <label htmlFor="lastName">Last Name</label>
                                    <input id="lastName" type="text" className="validate" required
                                           onChange={this.onChange}/>
                                </div>
                            </div>
                            <button className="btn waves-effect waves-light" type="submit" name="action">Register!
                            </button>
                        </form>
                    </div>
                    <div className="row">
                        {this.state.errorMessage && <Error message={this.state.errorMessage}/>}
                        {this.state.successMessage &&
                        <Success message={"User registered! Your new password is: " + this.state.successMessage}/>}
                    </div>
                </div>

            );
        } else {
            return (
                <div className="container">
                    {isSignedIn() ? <Error message={'403 Forbidden'}/> : <Error message={'401 Unauthorized'}/>}
                </div>
            )
        }
    }
};

