import React, {ChangeEvent, Component, FormEvent} from "react";
import isSignedIn from "../utils/isSignedIn";
import Error from "./error.component";
import {uploadFile} from "../api/uploadFileAction";
import {AxiosError, AxiosResponse} from "axios";
import Success from "./success.component";
import {LoggedInProps} from "../App";
import {UNAUTHORIZED_STATUS_CODE} from "../types/constants";

export interface UploadState {
    selectedFile?: File,
    errorMessage?: string,
    successMessage?: string
}

class Upload extends Component<LoggedInProps, UploadState> {

    state: UploadState = {
        selectedFile: undefined,
        errorMessage: undefined,
        successMessage: undefined
    };

    onChangeHandler = (event: ChangeEvent<HTMLInputElement>) => {
        this.setState({
            selectedFile: event.target.files![0]
        });
    };

    onSubmit = (event: FormEvent<HTMLFormElement>) => {
        event.preventDefault();
        const form: HTMLFormElement= document.getElementById("upload-form") as HTMLFormElement;
        const data = new FormData();
        data.append('file', this.state.selectedFile as File);
        uploadFile(data)
            .then((res: AxiosResponse) => {
                this.setState({
                    successMessage: res.data.data,
                    errorMessage: undefined
                });
                form.reset();
            })
            .catch((reason: AxiosError) => {

                if (reason.response!.status === UNAUTHORIZED_STATUS_CODE){
                    sessionStorage.clear();
                    this.props.setLoggedIn(false);
                }

                this.setState({
                    errorMessage: reason.response!.data.message,
                    successMessage: undefined
                });
                form.reset();
            })
    };

    render() {
        if (isSignedIn()) {
            return (
                <div className="container">
                    <div className="row">
                        <form onSubmit={this.onSubmit} id="upload-form">
                            <div className="col s12 m6 offset-m3">
                                <div className="card white">
                                    <div className="card-content">
                                        <span className="card-title">Upload file</span>
                                        <input type="file" name="file" onChange={this.onChangeHandler}/>
                                    </div>
                                    <div className="card-action">
                                        {this.state.selectedFile &&
                                        <button className="btn waves-effect waves-light" style={{marginTop: 10}}
                                                type="submit" name="action">Upload!
                                        </button>}
                                    </div>
                                </div>
                            </div>
                        </form>
                    </div>
                    <div className="row">
                        {this.state.errorMessage && <Error message={this.state.errorMessage}/>}
                        {this.state.successMessage && <Success message={this.state.successMessage}/>}
                    </div>
                </div>
            );
        } else {
            return (
                <div className="container">
                    <Error message={'401 Unauthorized'}/>
                </div>
            )
        }
    }
}

export default Upload;

