export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Applicant {
  id: string;
  effectiveDate: string;
  region: string;
  createdAt?: string;
  reference: string;
  amount: number;
  reasonCode?: string;
  productCode: string;
  score: number;
  priority?: number;
  updatedAt: string;
  status: string;
  note?: string;
  accountId: string;
  term: number;
  currency?: string;
  riskBand: string;
  customerId: string;
  feeAmount?: number;
  ratePercent: number;
  dueDate: string;
  attempts?: number;
  branchCode: string;
  limitAmount: number;
  channel?: string;
  active: boolean;
  approvedBy: string;
  externalId?: string;
  expiryDate: string;
}
