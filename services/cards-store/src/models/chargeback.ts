export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Chargeback {
  id: string;
  term: number;
  amount: number;
  limitAmount?: number;
  status: string;
  region: string;
  updatedAt?: string;
  channel: string;
  active: boolean;
  productCode?: string;
  externalId: string;
  accountId: string;
  reasonCode?: string;
  attempts: number;
  dueDate: string;
  expiryDate?: string;
  note: string;
  ratePercent: number;
  priority?: number;
  reference: string;
  score: number;
  createdAt?: string;
  riskBand: string;
  branchCode: string;
  feeAmount?: number;
  approvedBy: string;
  customerId: string;
  effectiveDate?: string;
  currency: string;
}
