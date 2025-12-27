import axios from 'axios'

const api = axios.create({
    baseURL: '/api', // Proxied by Vite to http://localhost:8080
    timeout: 5000
})

export const getClients = () => {
    return api.get('/clients')
}

export const getClientHistory = (name, start, end) => {
    return api.get('/client', {
        params: {
            name,
            start,
            end
        }
    })
}

export const getClientHistoryPage = (name, page, size) => {
    return api.get('/client/page', {
        params: {
            name,
            page,
            size
        }
    })
}
