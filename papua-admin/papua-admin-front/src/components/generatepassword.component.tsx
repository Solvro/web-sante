import React, {ChangeEvent, Component, FormEvent} from 'react';
import {LoggedInProps} from "../App";
import Error from "./error.component";
import {AxiosError, AxiosResponse} from "axios";
import Success from "./success.component";
import isSignedIn from "../utils/isSignedIn";
import isUserHasRole from "../utils/isUserHasRole";
import {ROLE_ADMIN} from "../types/constants";
import {generatePassword} from "../api/adminActions";
import {ErrorMessage, SuccessMessage} from "../types/interfaces";
import checkIfIsUnauthorized from "../utils/checkIfIsUnauthorized";

interface GeneratePasswordState extends ErrorMessage, SuccessMessage{
    username: string
}


export default class GeneratePassword extends Component<LoggedInProps, GeneratePasswordState> {

    state: GeneratePasswordState = {
        username: "",
        errorMessage: undefined,
        successMessage: undefined
    };

    onChange = (event: ChangeEvent<HTMLInputElement>) => {
        this.setState({
            username: event.target.value
        });
    };

    onSubmit = (event: FormEvent<HTMLFormElement>) => {
        event.preventDefault();
        generatePassword({data: this.state.username})
            .then((res: AxiosResponse) => this.setState({
                successMessage: "New password is: " + res.data.data,
                errorMessage: undefined
            }))
            .catch((reason: AxiosError) => {
                checkIfIsUnauthorized(reason, this.props);
                this.setState({
                    errorMessage: reason.response!.data.message,
                    successMessage: undefined
                })
            });
    };

    render() {
        if (isSignedIn() && isUserHasRole(ROLE_ADMIN)) {
            return (
                <div className="container">
                    <div className="row">
                        <h4 className="center">Change password of selected user</h4>
                        <form className="col s6 offset-s3" onSubmit={this.onSubmit}>
                            <div className="row">
                                <div className="input-field col s12">
                                    <label htmlFor="username">Username</label>
                                    <input id="username" type="text" className="validate" required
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
                    {isSignedIn() ? <Error message={'403 Forbidden'}/> : <Error message={'401 Unauthorized'}/>}
                </div>
            )
        }
    }
}
