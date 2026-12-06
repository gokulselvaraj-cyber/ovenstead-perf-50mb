export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Authorisation {
  id: string;
  dueDate: string;
  reference: string;
  attempts?: number;
  createdAt: string;
  riskBand: string;
  feeAmount?: number;
  region: string;
  externalId: string;
  amount?: number;
  currency: string;
  channel: string;
  priority?: number;
  productCode: string;
  accountId: string;
  active?: boolean;
  note: string;
  ratePercent: number;
  branchCode?: string;
  reasonCode: string;
  score: number;
  expiryDate?: string;
  term: number;
  updatedAt: string;
  effectiveDate?: string;
  status: string;
  customerId: string;
  limitAmount?: number;
  approvedBy: string;
}
